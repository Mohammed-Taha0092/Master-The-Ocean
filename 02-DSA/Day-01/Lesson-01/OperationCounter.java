import java.sql.Time;

public class OperationCounter {
    public static void main(String[] args) {
        int n = 10;
        int count = 0;
        System.out.println("Input Size: "+n);
        
        count = 0;
        for (int i=0;i < n;i++ ){
        count++;
        }         
        for (int j=0;j<n;j++){
        count++;
        }
        
        System.out.println("Total Operations: "+count);
        System.out.println("Time Complexity: O(n)");
        System.out.println("Auxiliary Space: O(1)");
    }
}
