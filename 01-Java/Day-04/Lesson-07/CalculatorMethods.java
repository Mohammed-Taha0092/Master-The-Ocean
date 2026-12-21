public class CalculatorMethods {
     static int add(int a, int b){
        return a+b;
    }

     static int multiply(int a, int b){
        return a*b;
    }

     static int divide(int a, int b){
        return a/b;
    }

     static int subtract(int a, int b){
        return a-b;
    }
    public static void main(String[] args) {
        System.out.println("Addition"+add(10, 20));
        System.out.println("Multiplication"+multiply(10, 20));
        System.out.println("Addition"+divide(10, 20));
        System.out.println("Addition"+subtract(10, 20));
    }

}
