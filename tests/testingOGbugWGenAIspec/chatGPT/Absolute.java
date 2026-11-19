package testingOGbugWGenAIspec.chatGPT;

public class Absolute {
    /*@ public normal_behavior
      @   ensures \result == num;
      @   assignable \nothing;
      @ also
      @ public exceptional_behavior
      @   signals (ArithmeticException e) num == Long.MIN_VALUE;
      @   assignable \nothing;
      @*/
    public /*@ pure @*/ long absoluteLong(long num) {
        if (0 <= num)
            return num;
        else
            return -num;
    }
}
