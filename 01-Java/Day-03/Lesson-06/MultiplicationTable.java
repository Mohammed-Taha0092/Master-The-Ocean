import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number: ");
        int number = sc.nextInt();
        
        System.out.print("How many Multiplications: ");
        int last = sc.nextInt();

        for(int i = 1; i <= last; i ++){
            
            System.out.println(number+" x " +(i)+ " = "+ (number * i));
            
        
        }
        sc.close();
    }
}
