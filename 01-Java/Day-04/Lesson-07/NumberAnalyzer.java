import java.util.Scanner;

public class NumberAnalyzer {
    static boolean isEven(int n){
        return n % 2 == 0;
    }
    static boolean isPrime(int n){
         if(n <= 1) return false;
        for(int i = 2; i <= Math.sqrt(n); i++){
            if(n % i == 0) return false;
        }
        return true; 
    }

    static long factorial(int n){
        long fact = 1;
        for(int i = 1; i <= n; i++){
            fact *= i;
        }
        return fact;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println("Even: " + isEven(n));
        System.out.println("Prime: " + isPrime(n));
        System.out.println("Factorial: " + factorial(n));
    }
}
