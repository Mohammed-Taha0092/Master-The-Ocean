public class SalaryCalculator {
    public static void main(String[] args) {
        int basicSalary = 50000;
        int Allowance = 10000;
        int Deduction = 5000;
        int Months = 12;
        
        System.out.println("===== SALARY CALCULATOR =====");
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Allowance: " + Allowance);
        System.out.println("Deduction: " + Deduction);
        System.out.println(" ");

        int grossSalary = basicSalary + Allowance ;
        int netSalary = grossSalary - Deduction ;
        int annualSalary = netSalary * Months;

        System.out.println("Gross Salary: "+ grossSalary);
        System.out.println("Net Salary: "+ netSalary);
        System.out.println("Annual Salary: "+annualSalary);


    }
}
