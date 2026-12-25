package ximena;


public class Cnt2 extends Cnt {

    public int w;

    //@ also
    //@ requires v != 0;
    //@ ensures v > 1;
    public void bump() {
        v = 1;
    }
}