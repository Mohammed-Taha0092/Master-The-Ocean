
import java.util.Scanner;
public class ArrayReverse {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("===== Array Reverse Program =====\n");
        
        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        
        int[] numbers = new int[n];

         System.out.print("Enter Elements: ");
        for(int i = 0; i< n; i++){
            
            numbers[i] = sc.nextInt();
            
        }

        System.out.print("Array Elements: \n");
        for(int i = 0; i< n; i++){
            
            System.out.print(numbers[i]+" ");
        }

       int left = 0;
       int right = numbers.length -1 ;

       while (left < right){
        int temp = numbers[left] ;
        numbers[left] = numbers[right] ;
        numbers[right] = temp ;

        
        left ++;
        right --;

       }

       System.out.println("\n\nReversed Array: ");
       for(int i = 0 ; i < numbers.length;i++){
        System.out.print(numbers[i]+" ");
       }

        System.out.println("\nTime Complexity: O(n)");
        System.out.println("Auxiliary Space: O(1)");

        sc.close();
    }
}
