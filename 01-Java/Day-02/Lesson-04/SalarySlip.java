import java.util.Scanner;

public class SalarySlip {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        String Name = sc.nextLine();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter basic salary: ");
        int basicSalary = sc.nextInt();
        sc.nextLine();

        System.out.println("\n===== SALARY SLIP =====\n");

        System.out.println("Employee Name: "+ Name);
        System.out.println("Employee ID: "+id);
        System.out.println("Basic Salary: "+basicSalary);

        double HRA = (double) ( 20 * basicSalary ) / 100 ;
        double DA = (double) (10 * basicSalary) / 100 ;
        double grossSalary = (double) basicSalary + HRA + DA ;
        double PF = (double) (12 * basicSalary) / 100 ;
        double netSalary = (double) grossSalary - PF ;

        System.out.println("HRA: "+HRA);
        System.out.println("DA: "+DA);
        System.out.println("Gross Salary: "+grossSalary);
        System.out.println("PF deduction: "+PF);
        System.out.println("Net Salary: "+netSalary);

        sc.close();
    }
}
