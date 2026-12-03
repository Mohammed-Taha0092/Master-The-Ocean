public class HalvingCounter {
    public static void main(String[] args) {
        
        int number = 128;
        int count = 0;
        while(number>1){
            number = number / 2;
            count++;

        System.out.println(number);
        }
    
        System.out.println("\nTotal Iterations: "+count);
        System.out.println("Time Complexity: O(log n)");
        System.out.println("Auxiliary Space: O(1)");
    }
}
