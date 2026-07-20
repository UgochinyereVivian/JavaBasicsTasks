import java.util.Scanner;

public class QuestionTwentyTwo{

      public static void main(String...ugo){
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter an integer and i will tell if its even or odd");
        int number = scanner.nextInt();
        
        if(number % 2 == 0)
            System.out.println(number + "is an even number");

        else
            System.out.println(number + "is an odd number");
        
    }
}
        
