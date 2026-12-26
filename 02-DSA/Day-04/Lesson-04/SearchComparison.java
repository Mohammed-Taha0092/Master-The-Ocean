import java.util.Scanner;

public class SearchComparison {
    static int LinearSearch(int[] arr, int target){
        for(int i = 0; i< arr.length;i++){
            if(arr[i] == target){
                return i;
            }
        }
        return -1;
    }
    static int BinarySearch(int[] arr, int target){
        int low = 0;
        int high = arr.length-1;
        while(low <=high){
            int mid = low + (high-low) / 2;

            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]<target){
                low = mid + 1;
            }
            else {
                high = mid -1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Array size: ");
        int size = sc.nextInt();

        int arr[] = new int[size];

        System.out.print("Enter Elements in Ascending order: ");
        for(int i = 0;i<size;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter Target: ");
        int target = sc.nextInt();

        int index = LinearSearch(arr, target);
        int index2 = BinarySearch(arr, target);
        if(index == -1){
            System.out.println("Target Not Found!!!");
        }
        else{
            System.out.println("Target Found at (Starting from 0): "+index);
        }

        if(index2 == -1){
            System.out.println("Binary Search: Target Not Found");
        } else {
            System.out.println("Binary Search: Target Found at index " + index2);
        }

        sc.close();
    }
}
