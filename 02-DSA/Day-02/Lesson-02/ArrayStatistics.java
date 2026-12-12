import java.util.Scanner;
public class ArrayStatistics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();
        
        int[] numbers =  new int[n];
        
        for (int i=0; i<n; i++){
            System.out.print("Enter Element "+i+": ");
            numbers[i] = sc.nextInt();
        }
                      
        System.out.println("\n===== ARRAY DETAILS =====\n");

        System.out.println("Total Element: "+numbers.length);

        int sum =0;
        for (int i = 0 ; i<numbers.length;i++){
            sum += numbers[i];
        }
        double average = (double) sum / numbers.length;

        System.out.println("Sum: "+sum);
        System.out.println("Average: "+average);

        int max = numbers[0];
        int min = numbers[0];

        for (int i = 1; i<numbers.length;i++){
            if(numbers[i]>max){
                max = numbers[i];
                
            }
            if (numbers[i]<min){
                min = numbers[i];
            }

        }
        System.out.println("Maximum: "+max);
        System.out.println("Minimum: "+min);

        sc.close();

    }
}
