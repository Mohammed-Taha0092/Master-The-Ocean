import java.util.Scanner;
public class PatternPrinter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a Number: ");
        int number = sc.nextInt();
        
        System.out.println("Pattern A");

        for(int i = 1; i<=number;i++){
            for(int j = 1; j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("\nPattern B");

        for(int i = number; i>=1;i--){
            for(int j = 1; j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("\nPattern C");

        for(int i = 1; i<=number;i++){
            for(int j = 1; j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }

        sc.close();
    }   
}
