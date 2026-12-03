// HammingDistance {
    

public class HammingDistance {
    public static void main(String[] args) {
        int x = 1;
        int y = 4;

        // Method calling
        int result = hammingDistance(x, y);

        System.out.println("Output: " + result);
    }

    // Method definition
    public static int hammingDistance(int x, int y) {
        int distance = 0;

        while (x > 0 || y > 0) {
            int bitX = x % 2;
            int bitY = y % 2;

            if (bitX != bitY) {
                distance++;
            }

            x = x / 2;
            y = y / 2;
        }

        return distance;
    }
}