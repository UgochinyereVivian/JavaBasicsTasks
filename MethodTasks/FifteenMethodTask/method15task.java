
import java.util.Scanner;

public class DifferenceTwoNumbers {

    public static int difference(int first, int second) {
        return first - second;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int first = input.nextInt();

        System.out.print("Enter second number: ");
        int second = input.nextInt();

        System.out.println(difference(first, second));
    }
}
