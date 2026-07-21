import java.util.Scanner;

public class HalfNumber {

    public static double half(int number) {
        return number / 2.0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        System.out.println(half(number));
    }
}
