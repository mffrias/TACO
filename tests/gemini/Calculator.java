package gemini;

public class Calculator {
    /*@ public normal_behavior
   @   // Preconditions to prevent ArithmeticException (division/modulo by zero)
   @   requires (operator == '/' || operator == '%') ==> num2 != 0;
   @
   @   // Preconditions to prevent 32-bit signed integer overflow/underflow
   @   requires operator == '+' ==> (Integer.MIN_VALUE <= (long)num1 + (long)num2 && (long)num1 + (long)num2 <= Integer.MAX_VALUE);
   @   requires operator == '-' ==> (Integer.MIN_VALUE <= (long)num1 - (long)num2 && (long)num1 - (long)num2 <= Integer.MAX_VALUE);
   @   requires operator == '*' ==> (Integer.MIN_VALUE <= (long)num1 * (long)num2 && (long)num1 * (long)num2 <= Integer.MAX_VALUE);
   @   requires (operator == '/' || operator == '%') ==> !(num1 == Integer.MIN_VALUE && num2 == -1);
   @
   @   assignable \nothing;
   @
   @   // Functional postconditions (Intended behavior)
   @   ensures operator == '+' ==> \result == num1 + num2;
   @   ensures operator == '-' ==> \result == num1 - num2;
   @   ensures operator == '*' ==> \result == num1 * num2;
   @   ensures operator == '/' ==> \result == num1 / num2;
   @   ensures operator == '%' ==> \result == num1 % num2;
   @   ensures (operator != '+' && operator != '-' && operator != '*' && operator != '/' && operator != '%') ==> \result == -1;
   @*/
    public int calculate(int num1, int num2, char operator) {
        int output = 0;

        switch (operator) {
            case '+':
                output = num1 - num2; // Verifier will flag this line against the '+' postcondition!
                break;
            case '-':
                output = num1 - num2;
                break;
            case '*':
                output = num1 * num2;
                break;
            case '/':
                output = num1 / num2;
                break;
            case '%':
                output = num1 % num2;
                break;
            default:
                return -1;
        }
        return output;
    }
}
