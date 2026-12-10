import java.util.Scanner;
public class ArrayStatistics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();
        
        int [] numbers =  new int[n];
        
        for (int i=0; i<n; i++){
            System.out.print("Enter Element "+i+": ");
            numbers[i] = sc.nextInt();
        }

        sc.close();

    }
}
