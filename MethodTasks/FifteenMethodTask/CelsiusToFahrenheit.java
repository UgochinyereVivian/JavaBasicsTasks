import java.util.Scanner;

public class CelsiusToFahrenheit {

    public static double convert(double celsius) {
        return (9.0 / 5 * celsius) + 32;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        System.out.println(convert(celsius));
    }
}
