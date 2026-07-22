import java.util.Scanner;

public class EqualityChecker{

    public static boolean checkEquality(int first, int second) {
        if(first == second)
            return true;
        return false;
        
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
