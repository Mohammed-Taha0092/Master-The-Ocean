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

        System.out.println("Choose option:");
        System.out.println("1. Max of two integers");
        System.out.println("2. Max of three integers");
        System.out.println("3. Max of two doubles");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        if(choice == 1){
            System.out.print("Enter first integer: ");
            int a = sc.nextInt();
            System.out.print("Enter second integer: ");
            int b = sc.nextInt();
            System.out.println("Max = " + max(a, b));
        }
        else if(choice == 2){
            System.out.print("Enter first integer: ");
            int a = sc.nextInt();
            System.out.print("Enter second integer: ");
            int b = sc.nextInt();
            System.out.print("Enter third integer: ");
            int c = sc.nextInt();
            System.out.println("Max = " + max(a, b, c));
        }
        else if(choice == 3){
            System.out.print("Enter first double: ");
            double a = sc.nextDouble();
            System.out.print("Enter second double: ");
            double b = sc.nextDouble();
            System.out.println("Max = " + max(a, b));
        }
        else{
            System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
