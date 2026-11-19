package copilot;

public class Absolute {
    /*@
   @ public normal_behavior
   @   ensures \result == (num >= 0 ? num : -num);
   @*/
    public /*@ pure @*/ long absoluteLong(long num) {
        if (0 <= num)
            return num;
        else
            return -num;
    }


}
//analysis TACO:
/*
*  * Command type            : check
    * Command label           : check_copilot_Absolute_absoluteLong

00002619  Translating Alloy to Kodkod

    * Solver                  : sat4j
    * Bit width               : 2
    * Max sequence            : 0
    * Skolem depth            : 0
    * Symmbreaking            : 20

00002692  Translating Kodkod to CNF

    * Primary vars            : 280
    * Total vars              : 8982
    * Clauses                 : 23592

00003334  Solving

    * Outcome                 : UNSAT: No failures were detected within the given scopes.
    * Solving time            : 799

00003468  Analysis finished
*
*
*
* */