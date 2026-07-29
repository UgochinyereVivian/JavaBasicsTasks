import java.util.Scanner;

public class SmallestChecker {

    public static int getSmallest(int first, int second) {
        if(first < second)
            return first;
        return second;
        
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
