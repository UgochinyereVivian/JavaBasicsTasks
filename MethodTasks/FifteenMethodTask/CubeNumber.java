import java.util.Scanner;

public class CubeNumber {

    public static int cube(int number) {
        return number * number * number;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        System.out.println("Cube = " + cube(number));
    }
}
