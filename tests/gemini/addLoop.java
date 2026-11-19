package gemini;
/*
Prompt for generative AI:geenrate the JML soecification for the following code: public static int addLoop(int x, int y) {
    int sum = x;
    if (y <= 0) {//if (y > 0) {
        int n = y;
        //@ decreasing n;
        while (n > 0) {
            sum = sum + 1;
            n = n - 1;
        }
    } else {
        int n = -y;
        //@ decreasing n;
        while (n > 0) {
            sum = sum - 1;
            n = n - 1;
        }
    }
    return sum;
}

*/

public class addLoop {
    public static int addloop(int x, int y)
/*@
  @ public normal_behavior
  @ ensures \result == x;
  @*/
    {
        int sum = x;
        if (y <= 0) {
            int n = y;
        /*@
          @ loop_invariant n <= 0;
          @ decreases n;
          @*/
            while (n > 0) {
                sum = sum + 1;
                n = n - 1;
            }
        } else {
            int n = -y;
        /*@
          @ loop_invariant n <= 0;
          @ decreases n;
          @*/
            while (n > 0) {
                sum = sum - 1;
                n = n - 1;
            }
        }
        return sum;
    }
}
/*store here your opinion about the quality of the generated spec
The specification given by gemini seem to be detailed, less concise as it targets several scenarios of the method to ensure no
errors happen.

 */

    /*store here your opinion about the quality of the generated code
The generated code appears to be correct, changing variables as prompted and following the correct binary search logic.     */

/*store here the result of the analysis with TACO
 * Outcome                 : UNSAT: No failures were detected within the given scopes.
 * Solving time            : 7368

 */

    /*if TACO's outcome was "SAT: A failure has been detected", store here
    the source code of the method in folder "generated" that describes the
    counterexample. Otherwise report "UNSAT".
    UNSAT
     */