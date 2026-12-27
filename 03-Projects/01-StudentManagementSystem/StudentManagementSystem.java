import java.util.Scanner;
public class StudentManagementSystem {
    static void showMenu(){

    }

    static void addStudent(){
        System.out.println("Add Student selected");
    }

    static void displayStudents(){
        System.out.println("Display All Students");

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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

         boolean running = true;
        while(running){
            System.out.println("Enter Your Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("");
                    break;
            
                default:
                    break;
            }
        }

    }
}
