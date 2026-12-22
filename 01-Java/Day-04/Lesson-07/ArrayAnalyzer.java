import java.util.Scanner;

public class ArrayAnalyzer {

    static int sum(int[] arr){
        int total = 0;
        for(int num : arr){
            total += num;
        }
        return total;
    }

    static int min(int[] arr){
        int m = arr[0];
        for(int num : arr){
            if(num < m){
                m = num;
            }
        }
        return m;
    }

    static int max(int[] arr){
        int m = arr[0];
        for(int num : arr){
            if(num > m){
                m = num;
            }
        }
        return m;
    }

    static double average(int[] arr){
        return (double) sum(arr) / arr.length;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " numbers:");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

    
        System.out.println("Sum: " + sum(arr));
        System.out.println("Minimum: " + min(arr));
        System.out.println("Maximum: " + max(arr));
        System.out.println("Average: " + average(arr));
    }
}