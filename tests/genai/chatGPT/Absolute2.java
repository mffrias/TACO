package genai.chatGPT;

public class Absolute2 {
//prompt:generate a JML specification for the following code: public /*@ pure @*/ long absoluteLong(long num) { if (0 <= num) return num; else return num;
//ChatGPT accurately spots and fixes the error

    /*@
      @ public normal_behavior
      @   requires num != Long.MIN_VALUE;
      @   ensures \result >= 0;
      @   ensures (num >= 0 ==> \result == num);
      @   ensures (num < 0 ==> \result == -num);
      @*/

    //Java code generated:
    public /*@ pure @*/ long absoluteLong(long num) {
        if (0 <= num)
            return num;
        else
            return -num;
    }

}