
    
public class SuperPow {
    public static void main(String[] args) {
        int a = 2;
        int[] b = {3};

        // Method calling
        int result = superPow(a, b);

        System.out.println("Output: " + result);
    }

    // Method definition
    public static int superPow(int a, int[] b) {
        int result = 1;

        for (int i = 0; i < b.length; i++) {
            result = (powMod(result, 10) * powMod(a, b[i])) % 1337;
        }

        return result;
    }

    // Helper method definition
    public static int powMod(int base, int exp) {
        base = base % 1337;
        int res = 1;

        for (int i = 0; i < exp; i++) {
            res = (res * base) % 1337;
        }

        return res;
    }
}