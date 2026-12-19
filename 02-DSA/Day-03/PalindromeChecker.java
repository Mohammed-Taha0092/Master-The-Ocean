import java.util.Scanner;
public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String st = sc.nextLine();

        int left = 0;
        int right = st.length()-1;
        boolean palindrome = true;
        
        while(left < right){
            if(st.charAt(left) != st.charAt(right)){
                palindrome = false;
                break;
            }
            else{
                left++;
                right--;
            }
        }
        System.out.println("Srring: "+palindrome);
        sc.close();
    }
}
