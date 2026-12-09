import java.util.Scanner;

public class SmartShoppingBill {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter customer name: ");
        String cName = sc.nextLine();
        
        System.out.print("Enter product name: ");
        String pName = sc.nextLine();

        System.out.print("Enter product price: ");
        int productPrice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();
        sc.nextLine();

        System.out.print("Are you a premium member (true/false)? ");
        boolean premiumMemeber = sc.nextBoolean();

        System.out.println("\n===== SMART SHOPPING BILL =====\n");

        System.out.println("Customer: "+cName);
        System.out.println("Product: "+pName);

        double Subtotal = (double) productPrice * quantity ;
        System.out.println("Subtotal: "+Subtotal);

        if (premiumMemeber == true){
             double premiumDiscount = Subtotal * 15 / 100;
             System.out.println("Discount: "+premiumDiscount);

             double afterPdiscount = Subtotal - premiumDiscount ;
             System.out.println("After Discount: "+afterPdiscount);

             double PTax = afterPdiscount * 5 / 100 ;
             System.out.println("Tax: "+PTax);

             double finalpAmount = afterPdiscount + PTax;
             System.out.println("Final Amount: "+finalpAmount);
        }
        else {
            
            if (Subtotal >= 2000){
                double nonpremiumDiscount = Subtotal * 10 / 100 ;
                System.out.println("Dsicount: "+nonpremiumDiscount);            
                
                double afterNdiscount = Subtotal - nonpremiumDiscount;
                System.out.println("After Discount: "+afterNdiscount);

                double nTax = afterNdiscount * 5 / 100 ;
                System.out.println("Tax: "+nTax);

                double finalnAmount = afterNdiscount + nTax;
                System.out.println("Final Amount: "+finalnAmount);
            
            }
            else {   

                double oTax = Subtotal * 5 / 100 ;
                System.out.println("Tax: "+oTax);

                double finaloAmount = Subtotal + oTax;
                System.out.println("Final Amount: "+finaloAmount);                
            }
        }

        sc.close();

    }    
}
