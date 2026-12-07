public class EligibilityChecker {
    public static void main(String[] args) {

        int age = 20;
        double cgpa = 8.5;
        boolean knowsJava = true;
        boolean knowsPython = false;
        boolean isAvailable = true;

        System.out.println("======= INTERNSHIP CHECKER =======\n");
        System.out.println("Age: " + age);
        System.out.println("CGPA: " + cgpa);

       
        boolean programmingRequirement = knowsJava || knowsPython;
        System.out.println("Programming Requirement: " + programmingRequirement);

        System.out.println("Available: " + isAvailable);

      
        boolean isEligible = (age >= 18) && (cgpa >= 7.5) && programmingRequirement && isAvailable;

    
        String finalResult = isEligible ? "Eligible" : "Not eligible";

        System.out.println("\nFinal Result: " + finalResult);
    }
}