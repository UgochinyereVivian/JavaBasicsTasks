public class Calculator{

    public static void main(String...ugo){
        System.out.println(divide(6,2));
        System.out.println(multiply(6,2));
        System.out.println(isDivisible(10,2,10,5,7,9,8));
        greet();
        System.out.println(doubleIt(6));
        System.out.println(isNegative(2));

        timeTable(20);

        System.out.println(getAverage(6,2,10));

        System.out.println(isRange(6,4,10));

    }





public static int divide(int firstInteger, int secondInteger){
    int result = 0;
    if(secondInteger != 0){
        result = firstInteger/secondInteger;
        return result;
    }
return 0;
    
}





public static int multiply(int firstInteger, int secondInteger){
    int result = firstInteger * secondInteger;
    return result;
    
}




public static boolean isDivisible(int firstInteger, int ... continued){

//    int length = continued.length();

    for (int number : continued) {

      if(firstInteger % 5 == 0){
        if(number % 5 == 0)
          return true; 
          
      }   

    }
    return false;
    
}




public static void greet( ){
   System.out.println("welcome to java");
    
}




public static int doubleIt( int number){
    return number * 2;
    
}



public static boolean isNegative( int number){
        if(number > 0)
          return false;    

    
    return true;
    
}




public static void timeTable(int number){

    int counter = 0;

    for(int count = 1; count <= 1000; count++){
        if(count % number == 0){

            if(counter == 5){
                break;
            }

            System.out.print(count + ", ");
            counter++;
        }
    }
        System.out.println();
            
}




public static int getAverage(int firstInteger, int secondInteger, int thirdInteger){
    
    int average = (firstInteger + secondInteger + thirdInteger)/3;
    return average;
        
}



public static boolean isRange(int n, int low, int high){
    if(n >= low && n <= high)
        return true;
    return false;
    
}


}
