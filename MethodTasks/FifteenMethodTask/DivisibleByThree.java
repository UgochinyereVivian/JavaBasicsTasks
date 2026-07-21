import java.util.Scanner;

public class DivisibleByThree {

    public static boolean isDivisibleByThree(int number) {
        return number % 3 == 0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        System.out.println(isDivisibleByThree(number));
    }
}
