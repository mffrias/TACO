package gemini;
//Using Bug02
public class Fibonacci {

    public long fib[];
    /*@ public normal_behavior
  @   requires 2 <= size && size < 93;
  @   ensures fib != null;
  @   ensures fib.length == size;
  @   ensures fib[0] == 0;
  @   ensures fib[1] == 1;
  @
  @ also
  @
  @ public exceptional_behavior
  @   requires !(2 <= size && size < 93);
  @*/
    public Fibonacci(int size) {
        if (2 <= size && size < 93) {
            fib = new long[size];
            fib[0] = 0;
            fib[1] = 1;

        } else {
            return;

        }
    }

}
