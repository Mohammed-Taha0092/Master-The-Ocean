public class ArraySum {
    public static void main(String[] args) {
        int count = 0;
        int[] numbers= {15,25,35,45,55};
        int sum = 0;
        
        for (int i=0;i<numbers.length;i++)
        {
            sum += numbers[i];
            count++;
        }
        System.out.println("Total sum: "+sum);
        System.out.println("Iterations: "+count);
        System.out.println("Time Complexity: O(n)");
        System.out.println("Auxiliary Space: O(1)");
    }
}
