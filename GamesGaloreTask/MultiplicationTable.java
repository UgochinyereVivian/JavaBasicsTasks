import java.util.ArrayList;

public class MultiplicationTable{
    private static final java.util.Scanner scanner = new java.util.Scanner(System.in);
    
    public static void main(String...ugo){
        displayMultiplicationTable(4);

    }
public static void displayMultiplicationTable(int  number){
        final int MULTIPLICATIONSTOPNUMBER = 12;
        for(int count = 1; count <= MULTIPLICATIONSTOPNUMBER; count++){
            int result = number * count;
            System.out.printf("%5d * %-5d = %7d\n", number, count, result);
        }
}


}
