import java.util.Scanner;

public class AddTen {

    public static int addTen(int number) {
        return number + 10;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        System.out.println(addTen(number));
    }
}

