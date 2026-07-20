import java.util.Scanner;

public class QuestionFifteen{

    public static void main(String...ugo){
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter distance in miles: ");
        int miles = scanner.nextInt();
        System.out.printf("%d miles in kilometers is: %f ", miles, convertMilesToKilometers(miles));

    }

public static double convertMilesToKilometers(int miles){
     double oneMileInKilometer = 1.60934;
     double totalKilometers = oneMileInKilometer * miles;
    return totalKilometers;

}

}


