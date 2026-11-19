package copilot;

public class copyArray {
    /*@
  @ requires a != null && b != null;
  @ requires 0 <= iBegin;
  @ requires iBegin <= iEnd;
  @ requires iEnd < a.length;
  @ requires iEnd < b.length;
  @
  @ assignable a[iBegin..iEnd];
  @
  @ ensures (\forall int i;
  @            iBegin <= i && i <= iEnd;
  @            a[i] == \old(b[i]));
  @
  @ ensures (\forall int i;
  @            0 <= i && i < a.length
  @            && (i < iBegin || i > iEnd);
  @            a[i] == \old(a[i]));
  @*/
    public static void copyArray(int[] b, int iBegin, int iEnd, int[] a) {
        int k = iBegin;

    /*@
      @ loop_invariant iBegin <= k && k <= iEnd + 1;
      @ loop_invariant
      @   (\forall int i;
      @      iBegin <= i && i < k;
      @      a[i] == b[i]);
      @ loop_invariant
      @   (\forall int i;
      @      k <= i && i <= iEnd;
      @      a[i] == \old(a[i]));
      @ decreasing iEnd - k + 1;
      @*/
        while (iEnd - k >= 0) {
            a[k] = b[k];
            k = k + 1;
        }
    }
}
