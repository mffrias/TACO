package gemini;

public class Find_First_Sorted {
    /*@ public normal_behavior
      @   requires arr != null;
      @   requires (\forall int i, j; 0 <= i && i < j && j < arr.length; arr[i] <= arr[j]);
      @   assignable \nothing;
      @   ensures (\result == -1) <==> (\forall int i; 0 <= i && i < arr.length; arr[i] != x);
      @   ensures (0 <= \result && \result < arr.length) ==>
      @           (arr[\result] == x && (\forall int i; 0 <= i && i < \result; arr[i] < x));
      @*/
    public static int findfirstinsorted(int[] arr, int x) {
        int lo = 0;
        int hi = arr.length;

    /*@ loop_invariant 0 <= lo && lo <= hi && hi <= arr.length;
      @ loop_invariant (\forall int i; 0 <= i && i < lo; arr[i] < x);
      @ loop_invariant (\forall int i; hi <= i && i < arr.length; x <= arr[i]);
      @ decreases hi - lo;
      @*/
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (x == arr[mid] && (mid == 0 || x != arr[mid-1])) {
                return mid;
            } else if (x <= arr[mid]) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return -1;
    }

}
