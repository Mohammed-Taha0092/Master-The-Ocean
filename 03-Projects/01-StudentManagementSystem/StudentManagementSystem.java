import java.lang.runtime.SwitchBootstraps;
import java.util.Scanner;
public class StudentManagementSystem {
    static void showMenu(){
        System.out.println("\n==== MENU ====\n");
        System.out.println("1.Add Student");
        System.out.println("2.Display Students");
        System.out.println("3.Search Student");
        System.out.println("4.Update Student");
        System.out.println("5.Delete Student");
        System.out.println("6.Exit");
    }

    static void addStudent(Scanner sc){
        if(studentCount>=MAX_STUDENTS){
            System.out.println("Student Storage is Full!!!");
            return;
        }
        else{
            System.out.print("Enter Student ID: ");
            studentIds[studentCount] = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            studentNames[studentCount] = sc.nextLine();

            System.out.print("Enter Age: ");
            studentAges[studentCount] = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Course: ");
            studentCourses[studentCount] = sc.nextLine();

            System.out.print("Enter Marks: ");
            studentMarks[studentCount] = sc.nextDouble();
            sc.nextLine();

            studentCount++;

            System.out.println("Student added successfully!");

        }
        
    }

    static void displayStudents(){
       if(studentCount==0){
        System.out.println("No Data Found");
        return;
       }
       else{
        for(int i=0;i<studentCount;i++){
            System.out.println("\n#"+studentCount);
            System.out.println("\nStudent ID: " + studentIds[i]);
            System.out.println("Name: " + studentNames[i]);
            System.out.println("Age: " + studentAges[i]);
            System.out.println("Course: " + studentCourses[i]);
            System.out.println("Marks: " + studentMarks[i]+"\n");
            }
       }

    }

    static void searchStudent(){
        System.out.println("Search Student");

    }

    static void updateStudent() { 
        System.out.println("Update Student");

    }

    static void deleteStudent() {
        System.out.println("Delete Student");

    }

    static final int MAX_STUDENTS = 100;

    static int[] studentIds = new int[MAX_STUDENTS];
    static String[] studentNames = new String[MAX_STUDENTS];
    static int[] studentAges = new int[MAX_STUDENTS];
    static String[] studentCourses = new String[MAX_STUDENTS];
    static double[] studentMarks = new double[MAX_STUDENTS];

    static int studentCount = 0;
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean running = true;
        while(running){

            showMenu();
            System.out.println("Enter Your Choice: ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                sc.nextLine();
                continue;
            }
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent(sc);
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4: 
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    running = false;
                    break;
            
                default:
                    System.out.println("Invalid choice!");
                
            }
        }

    }
}