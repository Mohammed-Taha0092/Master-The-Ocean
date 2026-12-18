import java.util.Scanner;
public class StringOperations {
   public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.nextLine();

        int length = s.length();
        System.out.println("Length: "+length);

        char Charatfirst = s.charAt(0);
        System.out.println("First Character: "+Charatfirst);

        char CharatLast = s.charAt(s.length()-1);
        System.out.println("Last Character: "+CharatLast);

        String Lowercase = s.toLowerCase();
        System.out.println("Lower Case: "+Lowercase);

        String Uppercase = s.toUpperCase();
        System.out.println("Upper Case: "+Uppercase);

        sc.close();
   } 
}
