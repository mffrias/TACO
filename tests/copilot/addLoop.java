package copilot;

public class addLoop {
    //prompt:
    /*Write the JML specification for the following code: public static int addLoop(int x, int y) {
        int sum = x;
        if (y <= 0) {//if (y > 0) {
            int n = y;
            while (n > 0) {
                sum = sum + 1;
                n = n - 1;
            }
        } else {
            int n = -y;
            while (n > 0) {
                sum = sum - 1;
                n = n - 1;
            }
        }
        return sum;
    }*/
    /*@
  @ public normal_behavior
  @   ensures \result == x + y;
  @   assignable \nothing;
  @*/
    public static int add(int x, int y) {
        int sum = x;
        if (y <= 0) {
            int n = y;
            while (n > 0) {
                sum = sum + 1;
                n = n - 1;
            }
        } else {
            int n = -y;
            while (n > 0) {
                sum = sum - 1;
                n = n - 1;
            }
        }
        return sum;
    }

}
//SAT:
/*public HashMap getInstance() {
    try {
        copilot.addLoop instance = null;
        int x = 1223754014;
        int y = -1857025844;
* */
