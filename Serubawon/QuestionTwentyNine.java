import java.util.Scanner;

public class QuestionTwentyNine{

      public static void main(String...ugo){
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter your username ");
        String username = scanner.nextLine();

        System.out.println("enter your username ");
        int password = scanner.nextInt();
        
        if(username.toUpperCase().equals("ADMIN")){
            if(password == 1234){
                System.out.println("Access granted");
            }
        }
            
        else 
                System.out.println("Acess denied");

}
}
