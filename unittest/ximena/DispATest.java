package ximena;

import ar.edu.taco.regresion.CollectionTestBase;
import ar.uba.dc.rfm.dynalloy.visualization.VizException;

public class DispATest extends CollectionTestBase {

    @Override
    protected String getClassToCheck() {
        return "ximena.DispA";
    }



    public void test_run() throws VizException {
        setConfigKeyRelevantClasses("ximena.DispA, ximena.AQ, ximena.AbsP");
        setConfigKeyRelevancyAnalysis(true);
        setConfigKeyCheckNullDereference(true);
        setConfigKeyUseJavaArithmetic(true);
        setConfigKeyInferScope(true);
        setConfigKeyObjectScope(0);
        setConfigKeyIntBithwidth(6);
        setConfigKeyLoopUnroll(3);
        setConfigKeySkolemizeInstanceInvariant(true);
        setConfigKeySkolemizeInstanceAbstraction(false);
        setConfigKeyGenerateUnitTestCase(true);
        setConfigKeyAttemptToCorrectBug(false);
        setConfigKeyMaxStrykerMethodsPerFile(1);
        setConfigKeyRemoveQuantifiers(true);
        setConfigKeyUseJavaSBP(false);
        setConfigKeyUseTightUpperBounds(false);
        setConfigKeyTypeScopes("ximena.DispA:2, ximena.AQ:10, ximena.AbsP:12");
        check(GENERIC_PROPERTIES,"ximena_DispA_run(ximena_AbsP)",false);
    }


}
