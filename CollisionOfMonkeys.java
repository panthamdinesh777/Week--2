
//CollisionOfMonkeys
public class CollisionOfMonkeys {
    public static void main(String[] args) {
        int n = 3;

        // Method calling
        int result = monkeyMove(n);

        System.out.println("Output: " + result);
    }

    // Method definition
    public static int monkeyMove(int n) {
        int mod = 1000000007;
        long total = power(2, n, mod);
        return (int) ((total - 2 + mod) % mod);
    }

    // Helper method definition
    public static long power(long base, int exp, int mod) {
        long res = 1;

        while (exp > 0) {
            if (exp % 2 == 1) {
                res = (res * base) % mod;
            }
            base = (base * base) % mod;
            exp = exp / 2;
        }

        return res;
    }
}