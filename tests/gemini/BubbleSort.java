package gemini;
import gemini.SwapInArray;
public class BubbleSort {
    /*
      @   requires arr != null;
      @   assignable arr[*];
      @   ensures \result == arr;
      @   // 1. The resulting array is sorted in ascending order
      @   ensures (\forall int i; 0 <= i && i < arr.length - 1; arr[i] <= arr[i + 1]);
      @   // 2. The resulting array is a permutation of the original array (no elements lost/invented)
      @   ensures (\forall int val;
      @             (\num_of int i; 0 <= i && i < arr.length; arr[i] == val) ==
      @             (\num_of int i; 0 <= i && i < arr.length; \old(arr[i]) == val));
      @*/
    int[] bubbleSort(int arr[]) {
        SwapInArray s = new SwapInArray();
        int n = arr.length;
        /*@ loop_invariant 0 <= i && i <= (n == 0 ? 0 : n - 1);
          @ // The last 'i' elements are in their final sorted positions
          @ loop_invariant (\forall int k; n - i <= k && k < n - 1; arr[k] <= arr[k + 1]);
          @ // Every element in the unsorted prefix is <= every element in the sorted suffix
          @ loop_invariant (\forall int p, q; 0 <= p && p < n - i && n - i <= q && q < n; arr[p] <= arr[q]);
          @ // Elements remain a permutation of the original array
          @ loop_invariant (\forall int val;
          @                  (\num_of int k; 0 <= k && k < n; arr[k] == val) ==
          @                  (\num_of int k; 0 <= k && k < n; \old(arr[k]) == val));
          @ decreases (n - 1) - i;
          @*/
        for (int i = 0; i < n - 1; i++) {

            /*@ loop_invariant 0 <= j && j <= n - i - 1;
              @ // arr[j] holds the maximum value seen so far in [0..j]
              @ loop_invariant (\forall int k; 0 <= k && k < j; arr[k] <= arr[j]);
              @ // Sorted suffix invariants preserved from outer loop
              @ loop_invariant (\forall int k; n - i <= k && k < n - 1; arr[k] <= arr[k + 1]);
              @ loop_invariant (\forall int p, q; 0 <= p && p < n - i && n - i <= q && q < n; arr[p] <= arr[q]);
              @ // Elements remain a permutation of the original array
              @ loop_invariant (\forall int val;
              @                  (\num_of int k; 0 <= k && k < n; arr[k] == val) ==
              @                  (\num_of int k; 0 <= k && k < n; \old(arr[k]) == val));
              @ decreases (n - i - 1) - j;
              @*/
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j + 1] < arr[j]) {
                    s.swap(j, j + 1, arr);
                }
            }
        }
        return arr;
    }

    /*@ public normal_behavior
      @   requires args != null;
      @   assignable \nothing;
      @*/
    public static void main(String[] args) {
        BubbleSort b = new BubbleSort();
        int[] arr = new int[2];

        arr[0] = -2147483646;
        arr[1] = -2147483648;
        int[] a = b.bubbleSort(arr);
    }
}
