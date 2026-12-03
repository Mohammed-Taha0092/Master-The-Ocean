public class ComplexityDemo {
    public static void main(String[] args) {

        int n = 100;
        int count = 0;

        // O(1) - Constant
        count = 1;

        System.out.println("O(1): " + count);

        // O(n) - Linear
        count = 0;

        for (int i = 0; i < n; i++) {
            count++;
        }

        System.out.println("O(n): " + count);

        // O(n^2) - Quadratic
        count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                count++;
            }
        }

        System.out.println("O(n^2): " + count);

        // O(log n) - Logarithmic
        count = 0;
        int number = n;

        while (number > 1) {
            number = number / 2;
            count++;
        }

        System.out.println("O(log n): " + count);
    }
}