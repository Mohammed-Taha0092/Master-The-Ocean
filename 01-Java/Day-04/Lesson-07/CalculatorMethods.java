import java.util.Scanner;
public class CalculatorMethods {
     static int add(int a, int b){
        return a+b;
    }

     static int subtract(int c, int d){
        return c-d;
    }

     static double divide(double e, double f){
        return e/f;
    }

     static int multiply(int g, int h){
        return g*h;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Addition ---");
        System.out.print("Enter First Number: ");
        int a = sc.nextInt();
        System.out.print("Enter Second Number: ");
        int b = sc.nextInt();
        System.out.println("Addition: "+(add(a, b)));

        System.out.println("\n--- Subtraction ---");
        System.out.print("Enter First Number: ");
        int c = sc.nextInt();
        System.out.print("Enter Second Number: ");
        int d = sc.nextInt();
        System.out.println("Subtraction: "+subtract(c, d));

        System.out.println("\n--- Divivde ---");
        System.out.print("Enter First Number: ");
        double e = sc.nextDouble();
        System.out.print("Enter Second Number: ");
        double f = sc.nextDouble();
        System.out.println("Divide: "+divide(e, f));


        System.out.println("\n--- Multiplication ---");
        System.out.print("Enter First Number: ");
        int g= sc.nextInt();
        System.out.print("Enter Second Number: ");
        int h = sc.nextInt();
        System.out.println("Multiplication: "+multiply(g, h));
        

    }

}
