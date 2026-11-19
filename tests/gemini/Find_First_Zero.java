package gemini;

public class Find_First_Zero {
    /*@ public normal_behavior
      @ requires x != null;
      @ assignable \nothing;
      @ ensures (\exists int i; 0 <= i && i < x.length; x[i] == 0)
      @          ==> (0 <= \result && \result < x.length &&
      @               x[\result] == 0 &&
      @               (\forall int j; 0 <= j && j < \result; x[j] != 0));
      @ ensures !(\exists int i; 0 <= i && i < x.length; x[i] == 0)
      @          ==> \result == -1;
      @*/
    public static /*@ pure @*/ int findFirstZero(int[] x) {
        if (x.length == 0) {
            return -1;
        } else {
            int index = 0;
            /*@ loop_invariant 0 <= index && index <= x.length;
              @ loop_invariant (\forall int j; 0 <= j && j < index; x[j] != 0);
              @ decreases x.length - index;
              @*/
            while (x.length + index > 0 && x[index] != 0) {
                index = index + 1;
            }
            if (x.length - index == 0) {
                index = -1;
            }
            return index;
        }
    }
}
