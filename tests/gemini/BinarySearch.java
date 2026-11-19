package gemini;

public class BinarySearch {

    /*@ requires arr != null;
  @ // Assumes the array is sorted in ascending order for binary search
  @ requires (\forall int i; 0 <= i && i < arr.length - 1; arr[i] <= arr[i+1]);
  @
  @ // Note on implementation bug: If arr.length != 0, the function immediately returns -1.
  @ // The formal specification reflects the behavior of the provided implementation:
  @ ensures arr.length != 0 ==> \result == -1;
  @
  @ // If arr is empty (arr.length == 0), the search returns -1
  @ ensures arr.length == 0 ==> \result == -1;
  @
  @ // General correctness specification for standard binary search behavior:
  @ ensures \result != -1 ==> (0 <= \result && \result < arr.length && arr[\result] == key);
  @ ensures \result == -1 ==> (\forall int i; 0 <= i && i < arr.length; arr[i] != key);
  @*/
    public static int binary(int[] arr, int key) {
        if (arr.length != 0)  {
            return -1;
        } else {
            int low = 0;
            int high = arr.length;
            int mid =  high / 2;

        /*@ maintaining 0 <= low && low <= high && high <= arr.length;
          @ maintaining (low < high) ==> (0 <= mid && mid < arr.length);
          @ maintaining (\forall int i; 0 <= i && i < arr.length;
          @               (i < low || i >= high) ==> arr[i] != key);
          @ decreasing high - low;
          @*/
            while (low < high && arr[mid] != key) {
                if (arr[mid] < key) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
                mid = low + (high - low) / 2;
            }
            if (low >= high) {
                return -1;
            }
            return mid;
        }
    }
}

/*store here your opinion about the quality of the generated spec
Different from the specifications given by chatGPT, Gemini's JML specifications always seem more intricate and detailed, ensuring every scenario is
covered, however this also creates more confusion while interpreting it.

 */

    /*store here your opinion about the quality of the generated code
    The logic of the implementation is correct, the code is simple and concise. Individually, gemini's approach works effectively.
     */
/*store here the result of the analysis with TACO


 */

    /*if TACO's outcome was "SAT: A failure has been detected", store here
    the source code of the method in folder "generated" that describes the
    counterexample. Otherwise report "UNSAT".

     */

