package ximena;

public class Cnt {
    public int v;

    //@ invariant v > 0;


    //@requires v == 0;
    //@ensures v == 1;
    public void bump() {
        v = 1;
    }
}