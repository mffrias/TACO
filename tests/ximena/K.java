package ximena;

public class K {

    //@ also
    //@ requires o != null;
    public boolean equals( /*@ nullable @*/ Object o) {
        return o != null;
    }
}