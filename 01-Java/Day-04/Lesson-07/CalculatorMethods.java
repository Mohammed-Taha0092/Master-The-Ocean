import java.util.Scanner;
public class CalculatorMethods {
     static int add(int a, int b){
        return a+b;
    }

     static int multiply(int a, int b){
        return a*b;
    }

     static double divide(double a, double b){
        return a/b;
    }

     static int subtract(int a, int b){
        return a-b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Addition: "+add());

        System.out.println("Subtraction: "+subtract(10, 8));
        System.out.println("Multiplication: "+multiply(1, 20));
        System.out.println("Divide: "+divide(2, 5));
        
    }

}
