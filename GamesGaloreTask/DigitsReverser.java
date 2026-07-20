import java.util.ArrayList;

public class DigitsReverser{
    private static final java.util.Scanner scanner = new java.util.Scanner(System.in);
    
    public static void main(String...ugo){
        System.out.println(countDownNumber("1234"));

    }

public static int countDownNumber(String number){
        String reversed = "";
        int length = number.length();

        for(int count = 0; count <= number.length()-1; count++){

            reversed += number.charAt(length-1);
            length--;
        }
       int reversedNumberToInt = Integer.parseInt(reversed);
       return reversedNumberToInt;
}


}
