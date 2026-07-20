import java.util.Scanner;

public class QuestionSeven{

    public static void main(String...ugo){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the item price to see calculated tax");
        int price = scanner.nextInt();

        double tax = calculateTax(price);

        System.out.printf("the total(tax inclusive) of the price is %.2f ", calculateTotal(price, tax));
    }

public static double calculateTax(int price){
    double tax = price * 0.07;
    return tax;

}

public static double calculateTotal(int price, double tax){
    double total = price + tax;
    return total;
}



}
