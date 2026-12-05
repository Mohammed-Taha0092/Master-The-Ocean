public class ShoppingBill {
    public static void main(String[] args) {
        
        int Shirt = 800 * 2;
        int Jeans = 1200 * 1;
        int Shoes = 1500 * 1;

        double Subtotal = (double) Shirt + Jeans + Shoes ;
        double Discount = (double) Subtotal * 10 / 100 ;
        double amountAfterDiscount = (double) Subtotal - Discount ;
        double Tax = (double) amountAfterDiscount * 5 / 100 ;
        double FinalAmount = amountAfterDiscount + Tax ; 

        System.out.println("======= SHOPPING BILL =======\n");
        System.out.println("Subtotal: "+ Subtotal);
        System.out.println("Discount: "+Discount);
        System.out.println("After Discount: "+amountAfterDiscount);
        System.out.println("Tax: "+Tax);
        System.out.println("Final Amount: "+FinalAmount);

    }
}
