public class TimeConverter {
    public static void main(String[] args) {
        
        int TotalSeconds = 7385;
        
        System.out.println("Total Seconds: "+TotalSeconds);

        int Hours = TotalSeconds / 3600 ; 
        int Secondremaining = TotalSeconds % 3600 ;
        
        System.out.println("\nHours: "+Hours);

        int newseconds = Secondremaining / 60 ;
        int Secondremaining2 = Secondremaining % 60 ;

        System.out.println("Minutes: "+newseconds);

        System.out.println("Seconds: "+Secondremaining2);
        
    }
}
