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
        
        increment();
        increment();
        decrement();
        display();
    }
}

