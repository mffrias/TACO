package genai.chatGPT;


/*
Prompt for GenAi:  Generate a JML specification for the following code:
*/


public class addLoop {

    /*@requires true;
      @ ensures \result == x + y;
     @*/
    public static int add(int x, int y) {
        int sum = x;

        if (y > 0) {
            int n = y;

        /*@
          loop_invariant sum + n == x + y;
          loop_invariant n >= 0;
          decreasing n;
        @*/
            while (n > 0) {
                sum = sum + 1;
                n = n - 1;
            }
        } else {
            int n = -y;

        /*@
          loop_invariant sum - n == x + y;
          loop_invariant n >= 0;
          decreasing n;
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


 */

    /*store here your opinion about the quality of the generated code
    The generated code follows a good logic that seems to work with different edge cases.
     */

/*store here the result of the analysis with TACO
** Outcome                 : UNSAT: No failures were detected within the given scopes.
    * Solving time            : 7423

00005825  Analysis finished
 */

    /*if TACO's outcome was "SAT: A failure has been detected", store here
    the source code of the method in folder "generated" that describes the
    counterexample. Otherwise report "UNSAT".
    * Outcome                 : SAT: A failure has been detected.
    * Solving time            : 19867

00022134  Analysis finished

counterexample: int x = -1548397375; int y = -2147483648;

     */

/*
 * Notes on previous failed tests
 * 1)File "tests/genai/chatGPT/addLoop.java", line 15, character 25 error: Syntax error: unexpected token: public
 * (removed "public"
 */

