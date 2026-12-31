package java.lang;

public class Object {

    /*@ public normal_behavior
      @   requires obj != null;
      @   ensures \result <==> this == obj;
      @ also
      @ public normal_behavior
      @   requires obj == null;
      @   ensures !\result;
      @*/
    public /*@ pure @*/ boolean equals(/*@ nullable @*/ Object obj) {
        if (obj != null)
            return this == obj;
        else
            return false;
    }

}