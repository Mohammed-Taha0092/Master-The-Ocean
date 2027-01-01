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
            int newId = sc.nextInt();
            sc.nextLine();

            for (int i = 0; i < studentCount; i++) {

                if (studentIds[i] == newId) {
                    System.out.println("Student ID already exists!");
                    return;
                }
            }

            studentIds[studentCount] = newId;

            System.out.print("Enter Name: ");
            studentNames[studentCount] = sc.nextLine();

            System.out.print("Enter Age: ");
            studentAges[studentCount] = readValidAge(sc);
            sc.nextLine();

            System.out.print("Enter Course: ");
            studentCourses[studentCount] = sc.nextLine();

            System.out.print("Enter Marks: ");
            studentMarks[studentCount] = readValidMarks(sc);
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
            System.out.println("Student ID: " + studentIds[i]);
            System.out.println("Name: " + studentNames[i]);
            System.out.println("Age: " + studentAges[i]);
            System.out.println("Course: " + studentCourses[i]);
            System.out.println("Marks: " + studentMarks[i]);
            }
       }

    }

    static void searchStudent(Scanner sc){
        if(studentCount == 0){
            System.out.println("No Student Available!!");
            return; 
        }
        else{
            System.out.println("Enter Student ID to search: ");
            int searchId = sc.nextInt();
            sc.nextLine();

            boolean found = false;
            for(int i=0; i < studentCount;i++){
                if(studentIds[i] == searchId){
                    System.out.println("\nStudent Found!");
                    System.out.println("ID: " + studentIds[i]);
                    System.out.println("Name: " + studentNames[i]);
                    System.out.println("Age: " + studentAges[i]);
                    System.out.println("Course: " + studentCourses[i]);
                    System.out.println("Marks: " + studentMarks[i]);

                    found = true;
                    break;
                }
                
            }
            if(!found){
                System.out.println("Student not found!!");
                }    
        }
    }

    static void updateStudent(Scanner sc) { 
        if(studentCount == 0){
            System.out.println("No students available!");
            return;
        }
        else{
            System.out.println("Student ID to Update: ");
            int searchId = sc.nextInt();
            sc.nextLine();

            boolean found = false;
            for(int i = 0; i< studentCount; i++){
                if (studentIds[i]==searchId){
                    System.out.println("\nStudent Found");

                    System.out.print("Enter New Name: ");
                    studentNames[i] = sc.nextLine();

                    System.out.print("Enter New Age: ");
                    studentAges[i] = readValidAge(sc);
                    sc.nextLine();

                    System.out.print("Enter New Course: ");
                    studentCourses[i] = sc.nextLine();

                    System.out.print("Enter New Marks: ");
                    studentMarks[i] = readValidMarks(sc);
                    sc.nextLine();

                    System.out.println("Student Updated Successfully!!");

                    found = true;
                    break;
                }
            }
            if(!found){
                System.out.println("Student not Found!!");
            }
        }

    }

    static void deleteStudent(Scanner sc) {
        if(studentCount == 0){
            System.out.println("No Student Available");
            return;
        }
        else{
            System.out.println("Enter Student ID to Delete: ");
            int searchId = sc.nextInt();
            sc.nextLine();

            int index = -1;

        for (int i = 0; i < studentCount; i++) {

            if (studentIds[i] == searchId) {
            index = i;
            break;
            }
        } 
        if (index == -1) {
        System.out.println("Student not found!");
        return;
        }
        else{
            System.out.println("Are you sure you want to delete "+studentNames[index]+" ? (Y/N)");
            String confirmation = sc.nextLine();

            if (!confirmation.equalsIgnoreCase("Y")) {
                System.out.println("Deletion cancelled!");
                return;
            }
        }

        for (int i = index; i < studentCount - 1; i++) {

            studentIds[i] = studentIds[i + 1];
            studentNames[i] = studentNames[i + 1];
            studentAges[i] = studentAges[i + 1];
            studentCourses[i] = studentCourses[i + 1];
            studentMarks[i] = studentMarks[i + 1];
        }
        
        studentCount--;

        System.out.println("Student deleted successfully!");
    }

}

    static int readValidAge(Scanner sc){
        while(true){
            
                if(!sc.hasNextInt()){
                    System.out.println("Please enter a Valid Age: ");
                    sc.nextLine();
                    continue;
                }
                else{
                    int age = sc.nextInt();
                    sc.nextLine();

                    if(age >=1 && age <=120){
                        return age;
                    }
                    else{
                        System.out.println("Age Must be betwwen 1 and 120 !!");
                    }
                }
        }
        
    }
    
    static double readValidMarks(Scanner sc){

        while (true) {
            
                if (!sc.hasNextDouble()) {
                    System.out.println("Please enter valid marks!");
                    sc.nextLine();
                    continue;
                }
                else{
                    double marks = sc.nextDouble();
                    sc.nextLine();

                    if(marks >= 0 && marks <= 100){
                        return marks;
                    }
                    else{
                        System.out.println("Marks must be under 0 to 100");
                    }
                }

        }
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
                    searchStudent(sc);
                    break;
                case 4: 
                    updateStudent(sc);
                    break;
                case 5:
                    deleteStudent(sc);
                    break;
                case 6:
                    running = false;
                    break;
            
                default:
                    System.out.println("Invalid choice!");
                
            }
        }
        sc.close();
    }
}