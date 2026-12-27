/*
 * TACO: Translation of Annotated COde
 * Copyright (c) 2010 Universidad de Buenos Aires
 *
 * This program is free software; you can redistribute it and/or
 * modify it under the terms of the GNU General Public License
 * as published by the Free Software Foundation; either version 2
 * of the License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston, MA,
 * 02110-1301, USA
 */
package ar.edu.taco.jml;

import ar.edu.jdynalloy.ast.JSpecCase;
import ar.edu.jdynalloy.xlator.JType;
import ar.edu.taco.utils.jml.JmlAstClonerStatementVisitor;
import org.jmlspecs.checker.*;
import org.multijava.mjc.*;
import org.multijava.util.compiler.JavaStyleComment;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InheritedSpecsAndInvariantsSimplifier extends JmlAstClonerStatementVisitor {

	@SuppressWarnings("unchecked")
	@Override
	public void visitJmlCompilationUnit(JmlCompilationUnit self) {
		super.visitJmlCompilationUnit(self);
		JmlCompilationUnit newJmlCompilationUnit = (JmlCompilationUnit) this.getStack().pop();

		assert self.typeDeclarations().length == 1;

		JmlClassDeclaration theType = (JmlClassDeclaration)newJmlCompilationUnit.typeDeclarations()[0];

		String superTypeName = theType.superName();

		ArrayList<JmlMethodDeclaration> resultingMethods = new ArrayList<>();
		JmlInvariant[] theConjoinedInvs = null;

		if (!superTypeName.equals("java/lang/Object")) {
			JTypeDeclarationType superType = null;

			// Identify the Inhertited Type
			for (JCompilationUnitType t : (List<JCompilationUnitType>) this.getComplementaryInfo()) {
				assert t.typeDeclarations().length == 1;
				for (JTypeDeclarationType td : t.typeDeclarations()) {
					if (td.getCClass().qualifiedName().equals(superTypeName)){
						t.accept(this);
						superType = (JTypeDeclarationType)((JmlCompilationUnit) this.getStack().pop()).typeDeclarations()[0];
						break;
					}
				}
			}

			//Conjoin invariants and set them in the actual type.
			assert superType != null;

			JmlClassDeclaration theSuperClass = (JmlClassDeclaration) superType;
			int numSuperClassInvariants = theSuperClass.invariants().length;
			int selfClassInvariants = theType.invariants().length;

			theConjoinedInvs = new JmlInvariant[numSuperClassInvariants + selfClassInvariants];
			for (int i = 0; i < numSuperClassInvariants; i++){
				theConjoinedInvs[i] = ((JmlClassDeclaration) superType).invariants()[i];
			}
			for (int j = 0; j < selfClassInvariants; j++){
				theConjoinedInvs[numSuperClassInvariants + j] = ((JmlClassDeclaration) theType).invariants()[j];
			}

			ArrayList<JFieldDeclarationType> theModelFields = new ArrayList<>();
			for (JFieldDeclarationType jfd : theType.getModelFields()){
				theModelFields.add(jfd);
			}



			//Now for each method that overrides a method in the super class we need to inherit specs.
			//Those that do not override are kept as they are in the extending class.

			for (JmlMethodDeclaration md : (ArrayList<JmlMethodDeclaration>)theType.methods()){
				boolean foundMatchingMethod = false;
				JmlMethodDeclaration theNewMethod = md;
				String name = md.ident();
				JFormalParameter[] mdParams = md.parameters();
				CType[] paramTypes = new CType[mdParams.length];
				int i = 0;
				for (JFormalParameter jfp : mdParams){
					paramTypes[i] = jfp.getType();
					i++;
				}

				//Method name and parameter types are computed to compare with methods in the super class

				for (JmlMethodDeclaration scmd : (ArrayList<JmlMethodDeclaration>)theSuperClass.methods()){
					String scmdname = scmd.ident();
					JFormalParameter[] scmdParams = scmd.parameters();
					CType[] superClassParamTypes = new CType[scmdParams.length];
					int j = 0;
					for (JFormalParameter jfp : scmdParams){
						superClassParamTypes[j] = jfp.getType();
						j++;
					}

					boolean matchingMethods = true;
					if (name.equals(scmdname) && paramTypes.length == superClassParamTypes.length){
						for (int k = 0; k < paramTypes.length; k++){
							if (!paramTypes[k].getIdent().equals(superClassParamTypes[k].getIdent())){
								matchingMethods = false;
								break;
							}
						}
					}


					if (matchingMethods){
						foundMatchingMethod = true;

						JmlSpecCase[] theCurrentMethodSpecs = null;
						if (md.hasSpecification()) {
							theCurrentMethodSpecs = md.methodSpecification().specCases();
						}
						JmlSpecCase[] theSuperClassMethodSpecs = null;
						if (scmd.hasSpecification()) {
							theSuperClassMethodSpecs = scmd.methodSpecification().specCases();
						}

						int numCurrSpecCases = 0;
						int numSuperSpecCases = 0;
						if (theCurrentMethodSpecs != null){
							numCurrSpecCases = theCurrentMethodSpecs.length;
						}
						if (theSuperClassMethodSpecs != null){
							numSuperSpecCases = theSuperClassMethodSpecs.length;
						}
						JmlSpecCase[] conjoinedSpecs = new JmlSpecCase[numCurrSpecCases + numSuperSpecCases];
						for (int index1 = 0; index1 < numCurrSpecCases; index1++){
							conjoinedSpecs[index1] = theCurrentMethodSpecs[index1];
						}
						for (int index1 = 0; index1 < numSuperSpecCases; index1++){
							conjoinedSpecs[numCurrSpecCases + index1] = theSuperClassMethodSpecs[index1];
						}

						JmlExtendingSpecification newSpec = new JmlExtendingSpecification(new JmlSpecification(self.getTokenReference(), conjoinedSpecs, md.methodSpecification().redundantSpec()));
								//new JmlSpecification(self.getTokenReference(), conjoinedSpecs, md.methodSpecification().redundantSpec());
						theNewMethod = JmlMethodDeclaration.makeInstance(md.getTokenReference(), md.modifiers(), md.typevariables(), md.returnType(), md.ident(), md.parameters(), md.getExceptions(), md.body(), md.javadocComment(), md.body().getComments(), newSpec);
						resultingMethods.add(theNewMethod);
					}
				}
				if (!foundMatchingMethod){
					resultingMethods.add(md);
				}

			}
		} else {
			theConjoinedInvs = theType.invariants();
			resultingMethods = theType.methods();
		}

		ArrayList<JFieldDeclarationType> theFields = new ArrayList<>();
		for (JFieldDeclarationType jfdt : theType.getModelFields()){
			theFields.add(jfdt);
		}
		JmlClassDeclaration theNewTypeWithAddedInvariantsAndModifiedMethods =
				new JmlClassDeclarationExtension(
						theType,
						theConjoinedInvs,
						theType.representsDecls(),
						theType.constraints(),
						resultingMethods,
						theFields,
						theType.inners());



		ArrayList imported_units = new ArrayList();
		Collections.addAll(imported_units, newJmlCompilationUnit.importedUnits());
		JmlCompilationUnit compilationUnit = new JmlCompilationUnit(
				newJmlCompilationUnit.getTokenReference(),
				newJmlCompilationUnit.packageName(),
				null,
				newJmlCompilationUnit.importedPackages(),
				imported_units,
				new JTypeDeclarationType[]{theNewTypeWithAddedInvariantsAndModifiedMethods},
				newJmlCompilationUnit.tlMethods(),
				newJmlCompilationUnit.refinePrefix());

		this.getStack().push(compilationUnit);
	}
}
