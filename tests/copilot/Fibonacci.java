package copilot;

public class Fibonacci {

        /*@ public invariant fib != null;
          @ public invariant fib.length >= 2;
          @ public invariant fib[0] == 0;
          @ public invariant fib[1] == 1;
          @*/
        public long fib[];

        /*@ ensures fib != null;
          @ ensures fib.length == 2;
          @ ensures fib[0] == 0;
          @ ensures fib[1] == 1;
          @*/
        public Fibonacci() {
            fib = new long[2];
            fib[0] = 0;
            fib[1] = 1;
        }

        /*@ requires 2 <= size && size <= 93;
          @ ensures fib != null;
          @ ensures fib.length == size;
          @ ensures fib[0] == 0;
          @ ensures fib[1] == 1;
          @ signals (IllegalArgumentException e)
          @           !(2 <= size && size <= 93);
          @*/
        Fibonacci(int size) {
            if (2 <= size && size <= 93) {
                fib = new long[size];
                fib[0] = 0;
                fib[1] = 1;
            } else {
                throw new IllegalArgumentException();
            }
        }

        /*@ requires 0 <= index && index < fib.length;
          @ ensures \result == fib[index];
         @*/
        public long getFib(int index) {
            return fib[index];
        }

        /*@ requires fib != null;
          @ requires fib.length >= 2;
          @ ensures (\forall int i;
          @             2 <= i && i < fib.length;
          @             fib[i] == fib[i-2] + fib[i-1]);
          @*/
        public void fibCompute() {

            int index = 2;

        /*@ loop_invariant 2 <= index &&
          @                 index <= fib.length;
          @ loop_invariant (\forall int k;
          @                     2 <= k && k < index;
          @                     fib[k] == fib[k-2] + fib[k-1]);
          @ decreasing fib.length - index;
          @*/
            while (index < fib.length) {

                // BUGGY VERSION:
                fib[index] = fib[index - 2] + fib[index + 1];

                // Correct version should be:
                // fib[index] = fib[index - 2] + fib[index - 1];

                index++;
            }
        }

        /*@ ensures (i > 0 ==> \result == i + 1)
          @      && (i <= 0 ==> \result == 0);
          @*/
        public int mfrias(int i) {

            if (i > 0)
                return i + 1;

            return 0;
        }
    }

