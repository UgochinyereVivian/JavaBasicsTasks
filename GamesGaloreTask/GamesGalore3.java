import java.util.ArrayList;

public class MultiplicationTable{
    private static final java.util.Scanner scanner = new java.util.Scanner(System.in);
    
    public static void main(String...ugo){
        System.out.println(displayMultiplicationTable(4));

    }
public static void displayMultiplicationTable(int  number){
        int final MULTIPLICATIONSTOPNUMBER = 12;
        for(int count = 0; count <= MULTIPLICATIONSTOPNUMBER; count++){
            int result = number * count;
            System.out.printf("%d * %d = %d", number, count, result)
        }
}


}
