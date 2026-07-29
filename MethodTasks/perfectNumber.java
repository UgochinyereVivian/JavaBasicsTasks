
public class ClassTask2{

  public static String perfectNumber(int number) {
      int factorCounter = 0;

      if(number != 1){
        for(int count = 1; count <= number; count++){       
              if(number % count == 0)
                    factorCounter += count;            
             
        }
            
    }
       if(number == factorCounter)
            return "perfect number";
        return "not a perfect number";
   

    }

    public static void main(String...ugo) {
        System.out.println(perfectNumber(6));
    }



}
