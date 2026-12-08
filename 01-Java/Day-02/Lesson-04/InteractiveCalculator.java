import java.util.Scanner;

public class InteractiveCalculator {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("First Number: "); 
        int a = sc.nextInt();

        System.out.print("Second Number: ");
        int b = sc.nextInt();

        System.out.println("\n===== Calculator =====");

        int add = a + b;
        System.out.println("Addition: "+add);

        int sub = a - b;
        System.out.println("Subtraction: "+sub);

        int multiply = a * b;
        System.out.println("Multiplication: "+multiply);

        int IntDivision = a / b ;
        System.out.println("Integer Division: "+IntDivision);

        double  DeciDivision = (double) a / b;
        System.out.println("Decimal Division: "+DeciDivision);

        int Modulus = a % b;
        System.out.println("Remainder: "+Modulus);

        sc.close();
    }
}
