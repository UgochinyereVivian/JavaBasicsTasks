import java.util.Scanner;

public class QuestionTwo{

    public static void main(String...ugo){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = scanner.nextLine();
        System.out.println("Enter your age");
        int age = scanner.nextInt();

      System.out.printf("your name is %d and your age is %d", name, age);

    }
}
