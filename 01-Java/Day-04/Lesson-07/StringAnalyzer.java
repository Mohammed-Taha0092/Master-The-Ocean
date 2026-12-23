import java.util.Scanner;

public class StringAnalyzer {

    // Reverse a string
    static String reverse(String n) {
        String rev = "";
        for (int i = n.length() - 1; i >= 0; i--) {
            rev += n.charAt(i);
        }
        return rev;
    }

    // Count vowels and consonants
    static int[] countVowels(String input) {
        int vowels = 0;
        int consonants = 0;

        for (int i = 0; i < input.length(); i++) {
            char ch = Character.toLowerCase(input.charAt(i));
            if (ch >= 'a' && ch <= 'z') {
                if ("aeiou".indexOf(ch) >= 0) {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        return new int[]{vowels, consonants};
    }

    // Check palindrome
    static boolean isPalindrome(String st) {
        int left = 0;
        int right = st.length() - 1;

        while (left < right) {
            if (st.charAt(left) != st.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a String: ");
        String n = sc.nextLine();

        String reversed = reverse(n);
        int[] vc = countVowels(n);
        boolean palindrome = isPalindrome(n);

        System.out.println("Reverse String: " + reversed);
        System.out.println("Vowels: " + vc[0]);
        System.out.println("Consonants: " + vc[1]);
        System.out.println("Is Palindrome: " + palindrome);
    }
}