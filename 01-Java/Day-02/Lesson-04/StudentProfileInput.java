import java.util.Scanner;

public class StudentProfileInput {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Roll Number: ");
        int rollNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Full name: ");
        String fullName = sc.nextLine();
        
        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("CGPA: ");
        double cgpa = sc.nextDouble();
        sc.nextLine();

        System.out.print("College Name: ");
        String collegeName = sc.nextLine();
       

        System.out.print("Section: ");
        String section = sc.nextLine();


        System.out.println("\n===== STUDENT PROFILE =====\n");
        System.out.println("Roll Number: "+rollNumber);
        System.out.println("Full Name: "+fullName);
        System.out.println("Age: "+age);
        System.out.println("CGPA: "+cgpa);
        System.out.println("College Name: "+collegeName);
        System.out.println("Section: "+section);

        sc.close();
    }
    
}
