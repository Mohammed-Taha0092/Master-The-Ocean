
public class OverloadedMax {
    static int max(int a, int b){
        if(a>b){
            return a;
        }
        else{
            return b;
        }
        
    }

    static int max(int a, int b, int c){
        if(a>b && a>c ){
            return a;
        }
        else if(a<b && c<b){
            return b;
        }
        else {
            return c;
        } 
    }
    
    static double max(double a, double b){
        if(a>b){
            return a;
        }
        else{
            return b;
        }
    }

    public static void main(String[] args) {
        
        System.out.println(max(10, 20));
        System.out.println(max(10, 20, 30));
        System.out.println(max(2.5, 3.5));
    }
}
