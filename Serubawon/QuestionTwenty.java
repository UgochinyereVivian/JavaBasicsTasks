import java.util.Scanner;

public class QuestionTwentyOne{

    public static void main(String...ugo){
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter an integer and i will tell if its positive");
        int number = scanner.nextInt();
        
        if(number > 0){
            System.out.println(number + "is a positive number");
        }
    }
}
