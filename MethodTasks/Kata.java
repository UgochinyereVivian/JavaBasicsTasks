public class Kata{

    public static void main(String...args){
        
        for(int count = 0; count <= 10; ){
    }

    public static boolean isEven(int integer){
            if(number % 2 == 0)
               return true;
        return false;
                    
    }


    public static boolean isPrime(int integer){
        int count = 0;
        for(int index = 1; index <= integer; index++)
            if(number % 2 == 0)
               count++;
        }
        if(count != 2)
                return false;
        return true;
                    
    }

    public static int substract(int integer, int seconInteger){
        int result = integer - seconInteger;
            if(result < 0)
               return 0 - (result);
        return result;
                    
    }

    public static double divide(int integer, int seconInteger){
        if(seconInteger == 0) return 0;

        int result = integer/seconInteger;
        return result;
                    
    }



    public static int factors(int integer){
        int count = 0;
        for(int index = 1; index <= integer; index++)
            if(number % 2 == 0)
               count++;
        }
       
        return count;
                    
    }


    public static int factorial(int integer){
        int result = integer;
         System.out.print(integer + "*");
        for(int index = integer; index >= 1; index--)
            System.out.printf("%d *", index);
            result *= index;
        }
       
        return result;
                    
    }


    public static int square(int integer){
        return integer * integer;
                    
    }
