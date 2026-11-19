package copilot;

public class BinarySearch {
    /*@
  @ requires (\forall int i; 0 <= i && i < arr.length - 1;
  @              arr[i] <= arr[i + 1]);
  @
  @ ensures (\result == -1) ==>
  @            (\forall int i; 0 <= i && i < arr.length;
  @                arr[i] != key);
  @
  @ ensures (\result != -1) ==>
  @            (0 <= \result && \result < arr.length
  @             && arr[\result] == key);
  @
  @ assignable \nothing;
  @*/
    public static int binary(int[] arr, int key) {
        if (arr.length != 0) {
            return -1;
        } else {
            int low = 0;
            int high = arr.length;
            int mid = high / 2;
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
//Sat output: int[] arr = new int[100];
//    int key = -1093271561;
