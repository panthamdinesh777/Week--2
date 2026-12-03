//PowerOfThree 
public class PowerOfThree {
    public static void main(String[] args) {
        int n = 27;

        // Method calling
        boolean result = isPowerOfThree(n);

        System.out.println("Output: " + result);
    }

    // Method definition
    public static boolean isPowerOfThree(int n) {
        if (n <= 0) {
            return false;
        }

        while (n % 3 == 0) {
            n = n / 3;
        }

        return n == 1;
    }
}