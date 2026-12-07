public class TypeCastingDemo {
    public static void main(String[] args) {
        int a = 50;
        double A = a;
        System.out.println("Int to Double: "+A);

        double b= 99.99;
        int B = (int) b;
        System.out.println("Double to Int: "+B);

        int c=130;
        byte C = (byte) c;
        System.out.println("Int to Byte: "+C);

        char d='A';
        int D = (int) d;
        System.out.println("Char to Int: "+D);

        int e=66;
        char E=(char) e;
        System.out.println("Int to Char: "+E);

        int intdivison = 5 / 2;
        System.out.println("Integer Division: "+intdivison);

        float floatDivison = 5 / 2f;
        System.out.println("Decimal Divison: "+floatDivison);
        
    }
}
