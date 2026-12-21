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
        System.out.println("Addition: "+add(10, 20));
        System.out.println("Subtraction: "+subtract(10, 8));
        System.out.println("Multiplication: "+multiply(1, 20));
        System.out.println("Divide: "+divide(2, 5));
        
    }

}
