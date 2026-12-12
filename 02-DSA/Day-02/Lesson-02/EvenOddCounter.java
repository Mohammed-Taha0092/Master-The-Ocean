import java.util.Scanner;

public class EvenOddCounter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Size of Array: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter Element " + (i + 1) + ": ");
            numbers[i] = sc.nextInt();
        }

        System.out.print("\n======Even Odd Counter======\n");

        int evencount = 0;
        int oddcount = 0;
        int evenSum = 0;
        int oddSum = 0;

        for (int number : numbers) {
            if (number % 2 == 0) {
                evencount++;
                evenSum += number;
            } 
                
            else{
                oddcount++;
                oddSum += number;
            }
        }
        
        System.out.println("Even Numbers: " + evencount);
        System.out.println("Even Number Sum: "+evenSum);
        System.out.println("Odd Numbers: " + oddcount);
        System.out.println("Odd Number Sum: "+oddSum);

        sc.close();
    }
}
