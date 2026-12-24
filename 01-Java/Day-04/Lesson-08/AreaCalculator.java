public class AreaCalculator {

    public int area(int side) {
        return side * side;
    }

    public int area(int length, int width) {
        return length * width;
    }

    public double area(double radius) {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {
        AreaCalculator calc = new AreaCalculator();

        System.out.println("Square (5): " + calc.area(5));
        System.out.println("Rectangle (5, 10): " + calc.area(5, 10));
        System.out.println("Circle (3.0): " + String.format("%.2f", calc.area(3.0)));
    }
}