import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number: ");
        int number = sc.nextInt();
        
        for(int i =0; i <= 9; i ++){
            int a = i + 1 ;
            System.out.println(number+" x " +(i+1)+ " = "+ (number * a));

        }
        sc.close();
    }
}
