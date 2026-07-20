import java.util.ArrayList;

public class ExponentialCalculator{
    private static final java.util.Scanner scanner = new java.util.Scanner(System.in);
    
    public static void main(String...ugo){
        power(5,2);

    }

public static void power(int number, int raiseToPower){
         int power = number;
        for(int count = 1; count <= raiseToPower; count++){
            power *= count;
            System.out.printf("%5d ^ %-5d = %7d\n", number, count, power);
        }
       
}


}
