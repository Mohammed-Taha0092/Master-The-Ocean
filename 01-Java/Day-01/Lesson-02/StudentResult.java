public class StudentResult {
    public static void main(String[] args) {
        int Java = 85;
        int DSA=90;
        int Database=88;
        int cloudComputing=92;
        int softwareEngineering=80;
        
        int totalMarks = Java + DSA + Database + cloudComputing + softwareEngineering ;
        float averageMarks = totalMarks/5;
        float percentage = (totalMarks/500.0f) *100;

        System.out.println(" ===== STUDENT RESULT ===== \n");
        System.out.println("Total Marks: "+ totalMarks+ "/500");
        System.out.println("Average Marks: "+ averageMarks);
        System.out.println("Percentage: "+percentage+"%" );
    }
}
