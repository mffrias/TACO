package ximena;

// the call target is abstract; AQ.m returns true.
// p = an AQ makes run() return true, so `ensures !\result` is false of the code.
public class DispA {
    /*@ nullable spec_public @*/ AQ qf;   // makes AQ relevant; never read

    //@ ensures !\result;
    public boolean run( /*@ nullable @*/ AbsP p) {
        return p != null /*&& p.m()*/;
    }
}