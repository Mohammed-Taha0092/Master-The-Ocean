import java.util.Scanner;
public class OverloadedMax {
    static int max(int a, int b){
        if(a>b){
            return a;
        }
        else{
            return b;
        }
        
    }

    static int max(int a, int b, int c){
        if(a>b && a>c ){
            return a;
        }
        else if(a<b && c<b){
            return b;
        }
        else {
            return c;
        } 
    }
    
    static double max(double a, double b){
        if(a>b){
            return a;
        }
        else{
            return b;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First Number: ");
        int x = sc.nextInt();
        System.out.print("Enter Second Number: ");
        int y = sc.nextInt();
        System.out.println("Max of (" + x + ", " + y + ") = " + max(x, y)+"\n");

        System.out.print("Enter Third Number: ");
        int z = sc.nextInt();
        System.out.println("Max of (" + x + ", " + y + ") = " + max(x, y, z)+"\n");

         System.out.print("Enter first double: ");
        double d1 = sc.nextDouble();

        System.out.print("Enter second double: ");
        double d2 = sc.nextDouble();

        System.out.println("Max of (" + d1 + ", " + d2 + ") = " + max(d1, d2));
        sc.close();
    }
}
