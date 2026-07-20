import java.util.Scanner;

public class QuestionTwentyThree{

      public static void main(String...ugo){
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter your score to know your grade ");
        int score = scanner.nextInt();
        
        if(score >= 90 && score <= 100)
            System.out.println(score + " is an A");

            else 
                if(score >= 80 && score <= 89)
                    System.out.println(score + " is an B");

                else 
                    if(score >= 70 && score <= 79)
                        System.out.println(score + " is an C");

                        else 
                            if(score >= 60 && score <= 69)
                                System.out.println(score + " is an D");

                            else
                                 if(score  >= 0 && score < 60)
                                    System.out.println(score + " is an F");

                                 else
                                    System.out.println(score + " is not in the grading range");
        
    }
}
