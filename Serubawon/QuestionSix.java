import java.util.Scanner;

public class QuestionSix{

    public static void main(String...ugo){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number");
        int firstNumber = scanner.nextInt();
        System.out.println("Enter another number");
        int secondNumber = scanner.nextInt();

        System.out.printf("the sum of the numbers is %d\nthe product of the numbers is %d\nthe quotient of the numbers is %d", sum(firstNumber, secondNumber), product(firstNumber, secondNumber), quotient(firstNumber, secondNumber));
       
    }

public static int sum(int firstNumber, int secondNumber){
    int total = firstNumber + secondNumber;
    return total;

}

public static int product(int firstNumber, int secondNumber){
    int multipliedResult = firstNumber * secondNumber;
    return multipliedResult;
    
}

public static int quotient(int firstNumber, int secondNumber){
    int divisionResult = firstNumber / secondNumber;
    return divisionResult;
    
}

}
