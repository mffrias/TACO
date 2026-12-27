package ximena;

// a call through an Object reference to an override: K.equals says "equal to any non-null";
// Object.equals says identity. Under Java, a=K1,b=K2 (distinct) makes run() return true with a != b.
public class Disp {

    /*@ nullable spec_public @*/ K kf;   // makes K relevant; never read

    //@ ensures \result ==> a == b;
    public boolean run( /*@ nullable @*/ Object a, /*@ nullable @*/ Object b) {
        return a != null && a.equals(b);
    }
}