import java.util.Scanner;

public class QuestionTen{

    public static void main(String...ugo){
        
        Scanner scanner = new Scanner(System.in);

        
        System.out.println("Enter your firstname");
        String firstName = scanner.nextLine();

        System.out.println("Enter your lastname");
        String lastName = scanner.nextLine();

        System.out.println("Enter your year of birth");
        int yearOfBirth = scanner.nextInt();

        formatUsersProfile(firstName,lastName, calculateAge(yearOfBirth));

     }

public static int calculateAge(int yearOfBirth){
        int currentYear = 2025;
        int currentAge = currentYear - yearOfBirth;
      
        return currentAge;
}

public static void formatUsersProfile(String firstName, String lastName, int currentAge){
    System.out.printf("your name is %s,\nyour last name is %s\nand your current age is %d", firstName, lastName, currentAge);
        

}




}



