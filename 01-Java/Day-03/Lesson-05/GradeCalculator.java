import java.util.Scanner;
public class GradeCalculator {
    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter you Marks: ");
        int marks = sc.nextInt();

        System.out.println("Your Marks: "+marks);

        if(marks >= 90 && marks <= 100){
            System.out.println("Grade A");
        }
        else  if(marks >= 75 && marks <= 89){
            System.out.println("Grade B");
        }
        else  if(marks >= 60 && marks <= 74){
            System.out.println("Grade C");
        }
        else  if(marks >= 40 && marks <= 59){
            System.out.println("Grade D");
        }
        else  if(marks >= 0 && marks <= 39){
            System.out.println("Fail");
        }
        else{
            System.out.println("Invalid Marks");
        }
        sc.close();
    }
}
