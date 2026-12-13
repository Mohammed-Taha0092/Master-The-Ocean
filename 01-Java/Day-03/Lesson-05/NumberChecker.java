import java.util.Scanner;

public class NumberChecker {
   public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a Number: ");
    int number = sc.nextInt();

    System.out.println("Number Entered: "+number);

    if(number > 0){
        System.out.println(number+" is a Positive Number");
    }
    else if(number < 0){
        System.out.println(number+" is a Negative Number");
    }
    else if(number == 0){
        System.out.println(number+" is a Zero");
    }
    else {
        System.out.println("Invalid number");
    }
    sc.close();
   } 
}
