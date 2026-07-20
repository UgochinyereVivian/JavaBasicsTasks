
public class QuestionSixteen{

    public static void main(String...ugo){
      swapIntegers(10, 5);

    }

public static void swapIntegers(int firstInteger, int secondInteger){
    System.out.printf("firstInteger is is %d and second is %d\n", firstInteger, secondInteger);
    
    int swapIntegerHolder = firstInteger;
    firstInteger = secondInteger;
    secondInteger = swapIntegerHolder;

    System.out.printf("firstInteger is now %d and secondInteger is %d", firstInteger, secondInteger);

}

}
