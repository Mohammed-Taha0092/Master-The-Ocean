import java.util.Scanner;
public class DigitOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a Number: ");
        int number = sc.nextInt();

        
        int temp = number;
        int digitCount = 0;
        int digitSum = 0;
        int reversed = 0;
        
        while (temp > 0) {
            int digit = temp % 10;

            digitSum += digit;          
            reversed = reversed * 10 + digit; 
            digitCount++;             

            temp /= 10;
        }

        System.out.println("Total Digits: " + digitCount);
        System.out.println("Sum of Digits: " + digitSum);
        System.out.println("Reversed Number: " + reversed);

        sc.close();
    }
}
