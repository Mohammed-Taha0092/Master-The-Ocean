import java.util.Scanner;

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
        Scanner sc = new Scanner(System.in);
        AreaCalculator calc = new AreaCalculator();

        System.out.print("Enter side of square: ");
        int side = sc.nextInt();
        System.out.println("Square (" + side + "): " + calc.area(side));


        System.out.print("Enter length of rectangle: ");
        int length = sc.nextInt();
        System.out.print("Enter width of rectangle: ");
        int width = sc.nextInt();
        System.out.println("Rectangle (" + length + ", " + width + "): " + calc.area(length, width));


        System.out.print("Enter radius of circle: ");
        double radius = sc.nextDouble();
        System.out.println("Circle (" + radius + "): " + String.format("%.2f", calc.area(radius)));

        sc.close();
    }
}