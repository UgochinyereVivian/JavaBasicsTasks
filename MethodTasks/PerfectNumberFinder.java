
public class PerfectNumberFinder{

  public static boolean perfectNumber(int number) {
      int factorCounter = 0;

      if(number != 1){
        for(int count = 1; count <= number; count++){ 
            if(count < number){ 
              if(number % count == 0)
                    factorCounter += count;          
            }
        }
            
      }
       if(number == factorCounter)
            return true;
       return false;
   

    }

    public static void main(String...ugo) {
        System.out.println(perfectNumber(15));
    }



}
