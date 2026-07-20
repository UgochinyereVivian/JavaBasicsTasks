import java.util.ArrayList;

public class NumberCountDownApp{
    private static final java.util.Scanner scanner = new java.util.Scanner(System.in);
    
    public static void main(String...ugo){
        countDownNumber(5);

    }

public static void countDownNumber(int number){
         
        for(int count = number; count >= 1; count--){
            System.out.println(count);
            if(count == 1)
                System.out.println("blast off");
        }
       
}


}
