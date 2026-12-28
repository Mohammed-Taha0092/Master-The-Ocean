import java.util.Scanner;
public class StudentManagementSystem {
    static void showMenu(){
        System.out.println("==== MENU ====\n");
        System.out.println("1.Add Student");
        System.out.println("2.Display Students");
        System.out.println("3.Search Student");
        System.out.println("4.Update Student");
        System.out.println("5.Delete Student");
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

            showMenu();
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
