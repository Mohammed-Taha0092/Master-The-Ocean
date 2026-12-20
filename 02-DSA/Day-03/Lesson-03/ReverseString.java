import java.util.Scanner;
public class ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter a String: ");
        String n = sc.nextLine();
        System.out.println("Reverse String: ");
        
        for(int i = n.length()-1; i>=0;i--){
            System.out.println(n.charAt(i));
    }
    sc.close();
}

}
