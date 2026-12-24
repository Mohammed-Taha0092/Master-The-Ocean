import java.util.Scanner;

public class CounterDemo {
    static int counter = 0;

    static void increment(){
        counter++;
    }
    static void decrement(){
        counter--;
    }
    static void display(){
        System.out.println("Counter: "+counter);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
    
        while (true){
        System.out.print("Enter action (increment/decrement/display/exit): ");
        String action = sc.next().toLowerCase();

        if (action.equals("increment")){
            increment();
            display();
        }
        else if(action.equals("decrement")){
            decrement();
            display();
        } 
        else if (action.equals("display")) {
            display();
        } else if (action.equals("exit")) {
            System.out.println("Exiting...");
        break;
        }
        else{
            System.out.println("Invalid Action");
        }
        
        
        
    }
    sc.close();
}
}