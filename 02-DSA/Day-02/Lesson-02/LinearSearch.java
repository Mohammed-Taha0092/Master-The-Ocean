import java.util.Scanner;
public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        int[] number = new int[n];

        for(int i = 0; i< n ; i++){
            System.out.print("Enter Element "+(i+1)+": ");
            number[i] = sc.nextInt();

        }
        
        System.out.print("Enter Target Element: ");
        int target = sc.nextInt();

        System.out.println("===== SEARCH RESULT =====\n");
        System.out.println("Target: "+target);

        int foundIndex = -1;
        int Count = 0;
        for (int i = 0; i<number.length;i++){ 
            Count++;
            if (number[i]==target){

                foundIndex = i;
                break;


            }
            
        }
            
        System.out.println("Index Found: "+foundIndex);
        System.out.println("Comparison: "+(Count));

        if(foundIndex != -1){
            System.out.println("Result: Element Found");

        }
        else {
            System.out.println("Result: Element Not Found");
        }
        sc.close();


    }
}
