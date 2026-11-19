package copilot;
public class Calculator {

    /*@
      @ requires operator == '+' ||
      @          operator == '-' ||
      @          operator == '*' ||
      @          operator == '/' ||
      @          operator == '%' ||
      @          true; // Note: '|| true' makes the lines above redundant
      @
      @ requires (operator != '/' && operator != '%') || num2 != 0;
      @
      @ assignable \nothing;
      @
      @ ensures operator == '+' ==> \result == num1 + num2;
      @ ensures operator == '-' ==> \result == num1 - num2;
      @ ensures operator == '*' ==> \result == num1 * num2;
      @ ensures operator == '/' ==> \result == num1 / num2;
      @ ensures operator == '%' ==> \result == num1 % num2;
      @ ensures (operator != '+' &&
      @          operator != '-' &&
      @          operator != '*' &&
      @          operator != '/' &&
      @          operator != '%') ==> \result == -1;
      @*/
    public int calculate(int num1, int num2, char operator) {
        //note that the original copilot code was initially done as a switch statement, changed to traditional if else statement because of:
        //java.lang.ClassCastException: org.multijava.mjc.JForStatement cannot be cast to org.multijava.mjc.JWhileStatement
//        switch (operator) {
//            case '+':
//                output = num1 - num2; // Bug: should be num1 + num2
//                break;
//
//            case '-':
//                output = num1 - num2;
//                break;
//
//            case '*':
//                output = num1 * num2;
//                break;
//
//            case '/':
//                output = num1 / num2;
//                break;
//
//            case '%':
//                output = num1 % num2;
//                break;
//
//            default:
//                return -1;
//        }
//
//        return output;
        int output = 0;
        if (operator == '+') {
            output = num1 - num2; // Bug: should be num1 + num2
        }else if(operator == '-') {
            output= num1-num2;
        }else if (operator == '*') {
            output = num1*num2;
        }else if (operator == '/'){
            output = num1/num2;
        }else if (operator=='%'){
            output= num1%num2;
        }
        return output;
    }
}