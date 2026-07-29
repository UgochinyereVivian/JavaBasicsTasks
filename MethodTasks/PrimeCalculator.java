
public class PrimeCalculator {

  public static int sumPrime(int number) {
        int primeCounter = 0;

      if(number != 1){
        for(int count = 2; count <= number; count++){

              while(number % count == 0){ 
                    number = number/count;
                    primeCounter += count;
                    
                    
               }     
        }
            
    }
        return primeCounter; 
   


    }

    public static void main(String...ugo) {
        System.out.println(sumPrime(133));
    }



}
