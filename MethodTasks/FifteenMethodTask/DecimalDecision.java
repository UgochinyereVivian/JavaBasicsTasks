import java.util.Scanner;

public class DecimalDecision {

    public static int divide(int first, int second) {
        return first / second;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int first = input.nextInt();

        System.out.print("Enter second number: ");
        int second = input.nextInt();

        System.out.println(sum(first, second));
    }
}
