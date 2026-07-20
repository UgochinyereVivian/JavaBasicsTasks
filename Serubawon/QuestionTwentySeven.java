import java.util.Scanner;

public class QuestionTwentyThirtyThree{

      public static void main(String...ugo){
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter an integer ");
        int firstNumber = scanner.nextInt();

        System.out.println("enter an integer ");
        int secondNumber = scanner.nextInt();
      
}

public static int getSamllestNumber(int firstNumber, int secondNumber){
    int smallest;
    if(firstNumber < secondNumber)
        smallest = firstNumber;
    else
         smallest = secondNumber;
  return smallest;

}


public static int getLargestNumber(int firstNumber, int secondNumber){
    int largest;
    if(firstNumber > secondNumber)
        largest = firstNumber;
    else
         largest = secondNumber;
  return largest;

}


public static void determineIfEqual(int firstNumber, int secondNumber){
    int largest;
    if(firstNumber == secondNumber)
       System.out.println("numbers are equal ");
    else
         System.out.println("numbers are not equal ");

}



}
