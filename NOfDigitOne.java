public class NOfDigitOne {
    public static void main(String[] args) {
        int n = 13;

        // Method calling
        int result = countDigitOne(n);

        System.out.println("Output: " + result);
    }

    // Method definition
    public static int countDigitOne(int n) {
        int count = 0;
        long pos = 1;

        while (pos <= n) {
            long higher = n / (pos * 10);
            long curr = (n / pos) % 10;
            long lower = n % pos;

            count += higher * pos;

            if (curr == 1) {
                count += lower + 1;
            } else if (curr > 1) {
                count += pos;
            }

            pos = pos * 10;
        }

        return count;
    }
}