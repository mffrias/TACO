package copilot;

class SwapInArray {

    /*@
      @ requires array != null;
      @ requires 0 <= x && x < array.length;
      @ requires 0 <= y && y < array.length;
      @
      @ assignable array[x], array[y];
      @
      @ ensures array[x] == \old(array[y]);
      @ ensures array[y] == \old(array[x]);
      @
      @ ensures (\forall int k;
      @            0 <= k && k < array.length &&
      @            k != x && k != y;
      @            array[k] == \old(array[k]));
      @*/
    public void swap(int x, int y, int[] array) {

        int temp;

        temp = array[x];
        array[x] = array[y];
        array[y] = temp;
    }
}
