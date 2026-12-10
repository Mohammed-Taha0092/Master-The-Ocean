import java.util.Scanner;

public class ArrayDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        for (int i = 0; i < n; i++) {

            System.out.print("Enter element " + i + ": ");
            numbers[i] = sc.nextInt();
        }

        System.out.println("\n===== ARRAY DETAILS =====");

        System.out.println("Array Length: " + numbers.length);

        for (int i = 0; i < n; i++) {
            System.out.println("Index " + i + ": " + numbers[i]);
        }

        System.out.println("First Element: " + numbers[0]);
        System.out.println("Last Element: " + numbers[n - 1]);

        sc.close();
    }
}