import java.util.Scanner;
public class LargestNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("First Number: ");
        int a = sc.nextInt();

        System.out.print("Second Number: ");
        int b = sc.nextInt();

        System.out.print("Third Number: ");
        int c = sc.nextInt();

        if(a>b && a>c ){
            System.out.println("Largest Number is: "+a);
        }
        else if(a<b && c<b){
            System.out.println("Largest Number is: "+b);
        }
        else if(b<c && a<c ){
            System.out.println("Largest Number is: "+c);
        }
        else{
            System.out.println("Invalid Number");
        }
        sc.close();
    }
}
