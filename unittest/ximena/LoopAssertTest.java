package ximena;

import ar.edu.taco.regresion.CollectionTestBase;
import ar.uba.dc.rfm.dynalloy.visualization.VizException;

public class LoopAssertTest extends CollectionTestBase {

    @Override
    protected String getClassToCheck() {
        return "ximena.LoopAssert";
    }



    public void test_loop() throws VizException {
        setConfigKeyRelevantClasses("ximena.LoopAssert");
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
        setConfigKeyTypeScopes("ximena.LoopResult:5");
        check(GENERIC_PROPERTIES,"ximena_LoopAssert_loop(int)",false);
    }

    public static float avg(int a, int b) {
        float adiv2 = a/2.0f;
        float bdiv2 = b/2.0f;
        float add = adiv2 + bdiv2;
        return add;
    }

    public static float avgCorrect(int a, int b) {
        int sub = b-a;
        float subdiv2 = sub/2.0f;
        float add = a + subdiv2;
        return add;
    }


    public static int P(int n){
        if (n==0) {
            return 0;
        } else {
            if (n % 2 == 0){
                return 1 + P(n/2);
            } else {
                return P((n-1)/2);
            }
        }
    }





    public static String donRamon(int n) {
        if (n == 1) {
            return "Que paso, ";
        }
        else if (n == 2) {
            return donRamon(n - 1) + "que paso, ";
        }
        else if (n == 3) {
            return donRamon(n - 1) + "vamos ay?";
        }
        else if (n > 3) {
            return "Tenia que ser el Chavo del 8! " + donRamon(n - 1);
        }
        else {
            return "Ay! ";
        }
    }


    public static int Q(int n){
        if (n==0) {
            return 0;
        } else {
            if (n % 2 == 0){
                return 5 + Q(n/2);
            } else {
                return 2 + Q((n-1)/2);
            }
        }
    }


    public static boolean isOdd(int n){
        if (n==0){
            return false;
        }
        if (n==1){
            return true;
        }
        n = n-2;
        return isOdd(n);
    }

    public static void main(String[] args) {
        System.out.println(P(10));
        System.out.println(avgCorrect(-1111111111, 1111111111));
        System.out.println(donRamon(3));
        System.out.println(Q(10));
        System.out.println(isOdd(11));
    }

}
