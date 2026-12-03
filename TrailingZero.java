//TrailingZero
public class TrailingZero {
    public static void main(String[] args) {
        int n = 5;
        int result = trailingZeroes(n);

        System.out.println("Output: " + result);
    }

    public static int trailingZeroes(int n) {
        int count = 0;

        while (n > 0) {
            n = n / 5;
            count = count + n;
        }

        return count;
    }
}