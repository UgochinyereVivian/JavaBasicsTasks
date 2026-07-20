import java.util.Scanner;

public class QuestionThirteen{

    public static void main(String...ugo){
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter item price");
        double price = scanner.nextDouble();

        System.out.println("enter item quantity");
        int quantity = scanner.nextInt();

        double subtotal = calculateSubtotal(price, quantity);

        System.out.printf("the subtotal is %9.2f\nVAT is %17.2f\ngrandtotal is %11.2f", subtotal,  calculateVAT(subtotal), calculateGrandTotal(subtotal, calculateVAT(subtotal)));


    }

public static double calculateSubtotal(double price, int quantity){
    double subtotal = price * quantity;
    return subtotal;
}

public static double calculateVAT(double subtotal){
    double VATrate = 0.20;
    double VAT =  subtotal * VATrate;
    return VAT;
    
}

public static double calculateGrandTotal(double subtotal, double VAT){

   double grandTotal = subtotal + VAT;
   return grandTotal;

}

}
