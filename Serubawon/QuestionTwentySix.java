import java.util.Scanner;

public class QuestionTwentySix{

      public static void main(String...ugo){
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter your age ");
        int age = scanner.nextInt();
        
        if(age < 13)
            System.out.println("a persn at age " + age + " is a Child");

            
         else 
            if(age > 13 && age <= 17)
                System.out.println("a persn at age " + age + " is a Teenager");
            else 
                    if(age >= 18 && age <= 64)
                        System.out.println("a persn at age " + age + " is an adult");

                        else 
                            if(age >= 65)
                                System.out.println("a persn at age " + age + " na senior man");

                            else
                                System.out.println("age is not within my range");
