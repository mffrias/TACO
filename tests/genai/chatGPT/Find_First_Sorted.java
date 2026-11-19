package genai.chatGPT;
//Prompt: Generate a JML specification for a method that takes in a sorted integer array arr and an integer x, and returns
// the index of the first occurrence of x in the array. If x is not found, the method returns -1. The method uses binary search
// and ensures that the array is sorted in non-decreasing order.
public class Find_First_Sorted {
    /*@
  @ requires arr != null;
  @ requires (\forall int i; 0 <= i && i < arr.length - 1;
  @              arr[i] <= arr[i+1]);
  @
  @ ensures \result == -1 ==>
  @            (\forall int i; 0 <= i && i < arr.length;
  @                arr[i] != x);
  @
  @ ensures \result != -1 ==>
  @            (0 <= \result && \result < arr.length);
  @
  @ ensures \result != -1 ==>
  @            arr[\result] == x;
  @
  @ ensures \result != -1 ==>
  @            (\forall int i; 0 <= i && i < \result;
  @                arr[i] != x);
  @*/
    public static int findfirstinsorted(int[] arr, int x) {
        int lo = 0;
        int hi = arr.length;

        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (x == arr[mid] && (mid == 0 || x != arr[mid - 1])) {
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

/*store here your opinion about the quality of the generated spec
The generated JML specifications where thorough and clear. where no problems were found.
 */

    /*store here your opinion about the quality of the generated code
?The generated code is a good approach for the binary search and verified by the JML specifications
/*store here the result of the analysis with TACO

0
    /*if TACO's outcome was "SAT: A failure has been detected", store here
    the source code of the method in folder "generated" that describes the
    counterexample. Otherwise report "UNSAT".
        UNSAT
     */

