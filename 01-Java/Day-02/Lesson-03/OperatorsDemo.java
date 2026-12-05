    public class OperatorsDemo {
    public static void main(String[] args) {

        int a = 20;
        int b = 6;

        // Arithmetic operators
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Remainder: " + (a % b));

        // Relational operators
        System.out.println("Greater: " + (a > b));
        System.out.println("Equal: " + (a == b));

        // Logical operators
        System.out.println("AND: " + (a > 10 && b < 10));
        System.out.println("OR: " + (a < 10 || b < 10));

        // Ternary operator
        int maximum = a > b ? a : b;

        System.out.println("Maximum: " + maximum);
    }
}
