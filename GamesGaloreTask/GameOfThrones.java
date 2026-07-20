1
import java.util.Scanner;

public class GameOfThrones{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int sum = 0;
        int count = 0;

        while (true) {
            System.out.print("Enter a number: ");
            number = input.nextInt();

            if (number < 0) {
                break;
            }

            if (number > 0) {
                sum += number;
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No positive numbers entered.");
        } else {
            System.out.println("Average = " + (double) sum / count);
        }


//question 2

        System.out.print("Enter a letter: ");
        char letter = Character.toLowerCase(input.next().charAt(0));

        switch (letter) {
            case 'a':
            case 'b':
            case 'c':
                System.out.println("2");
                break;

            case 'd':
            case 'e':
            case 'f':
                System.out.println("3");
                break;

            case 'g':
            case 'h':
            case 'i':
                System.out.println("4");
                break;

            case 'j':
            case 'k':
            case 'l':
                System.out.println("5");
                break;

            case 'm':
            case 'n':
            case 'o':
                System.out.println("6");
                break;

            case 'p':
            case 'q':
            case 'r':
            case 's':
                System.out.println("7");
                break;

            case 't':
            case 'u':
            case 'v':
                System.out.println("8");
                break;

            case 'w':
            case 'x':
            case 'y':
            case 'z':
                System.out.println("9");
                break;

            default:
                System.out.println("Invalid input.");
        }



//question 3




        for (int i = 1; i <= 12; i++) {
            System.out.println("5 x " + i + " = " + (5 * i));
        }







//question 4

        System.out.print("Enter major (I, C, A): ");
        char major = Character.toUpperCase(input.next().charAt(0));

        System.out.print("Enter year (1-4): ");
        int year = input.nextInt();

        switch (major) {
            case 'I':
                System.out.print("Information Management ");
                break;

            case 'C':
                System.out.print("Computer Science ");
                break;

            case 'A':
                System.out.print("Accounting ");
                break;

            default:
                System.out.print("Invalid major");
                return;
        }

        switch (year) {
            case 1:
                System.out.println("Freshman");
                break;

            case 2:
                System.out.println("Sophomore");
                break;

            case 3:
                System.out.println("Junior");
                break;

            case 4:
                System.out.println("Senior");
                break;

            default:
                System.out.println("Invalid year");
        }


//question 5

        System.out.print("Enter n: ");
        int n = input.nextInt();

        int power = 2;

        for (int i = 1; i <= n; i++) {
            System.out.println("2^" + i + " = " + power);
            power *= 2;
        }



//question 6


        System.out.print("Enter a number: ");
        int number = input.nextInt();

        while (number >= 1) {
            System.out.println(number);
            number--;
        }

        System.out.println("Blast off!");



//question 7


        System.out.print("Enter a number: ");
        int number = input.nextInt();

        System.out.println("Factors:");

        for (int i = 1; i <= number; i++) {

            if (number % i == 0) {
                System.out.println(i);
            }

        }



    }
}
