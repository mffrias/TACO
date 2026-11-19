package copilot;
import copilot.SwapInArray;

public class BubbleSort {

        /*@
          @ requires arr != null;
          @ assignable arr[*];
          @ ensures \result == arr;
          @
          @ // The array is sorted in nondecreasing order
          @ ensures (\forall int i;
          @            0 <= i && i < arr.length - 1;
          @            arr[i] <= arr[i + 1]);
          @
          @ // The resulting array contains the same elements
          @ // as the original array (permutation property)
          @ ensures (\forall int v;
          @            (\num_of int i;
          @                0 <= i && i < arr.length;
          @                arr[i] == v)
          @            ==
          @            (\num_of int i;
          @                0 <= i && i < arr.length;
          @                \old(arr[i]) == v));
          @*/
        int[] bubbleSort(int[] arr) {

            SwapInArray s = new SwapInArray();
            int n = arr.length;

        /*@
          @ loop_invariant 0 <= i && i <= n;
          @ loop_invariant
          @   (\forall int k, l;
          @        n-i <= k && k < l && l < n;
          @        arr[k] <= arr[l]);
          @ decreases n - i;
          @*/
            for (int i = 0; i < n - 1; i++) {

            /*@
              @ loop_invariant 0 <= j && j <= n - i - 1;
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

        public static void main(String[] args) {

            BubbleSort b = new BubbleSort();

            int[] arr = new int[2];

            arr[0] = -2147483646;
            arr[1] = -2147483648;

            int[] a = b.bubbleSort(arr);

        }
    }




