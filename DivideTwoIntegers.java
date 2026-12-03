// DivideTwoIntegers
public class DivideTwoIntegers {
    public static void main(String[] args) {
        int dividend = 10;
        int divisor = 3;

        // Method calling
        int result = divide(dividend, divisor);

        System.out.println("Output: " + result);
    }

    // Method definition
    public static int divide(int dividend, int divisor) {
        boolean isNegative = (dividend < 0 && divisor > 0) || (dividend > 0 && divisor < 0);

        long a = dividend;
        if (a < 0) {
            a = -a;
        }

        long b = divisor;
        if (b < 0) {
            b = -b;
        }

        long quotient = 0;

        while (a >= b) {
            long temp = b;
            long multiple = 1;

            while (a >= temp + temp) {
                temp = temp + temp;
                multiple = multiple + multiple;
            }

            a = a - temp;
            quotient = quotient + multiple;
        }

        if (isNegative) {
            quotient = -quotient;
        }

        if (quotient > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        if (quotient < Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }

        return (int) quotient;
    }
}