import java.util.Scanner;

public class ClassTask {

    public static int sumPrime(int number) {
        int prmeCounter = 0;

        for(count = 1; count <= number; count++){
            if(number != 1){
                if(number % count == 0){
                    number = number/count;
                    prmeCounter += count;
                }
            }
      
        }
            return primeCounter; 
   
    }

    public static void main(String...ugo) {
        System.out.println(sumPrime(12));
    }
}
