public class BeginnersArrayTask{

    public static void main(String...args){
        
        for(int count = 0; count <= 10; ){
    }
    public static int findMaximum(int[] array){
        int largest = array[0];
        for(int index = 1; index <= array.length-1; index++)
            if(array[index] > largest) largest = array[index];
        return largest;
                  

    }


    public static int findSmallest(int[] array){
        int smallest = array[0];
        for(int index = 1; index <= array.length-1; index++)
            if(array[index] < smallest) smallest = array[index];
        return smallest;
                
        
    }


    public static int sum(int[] array){
        int sum = 0;
        for(int number : array)
            sum += number;
        return sum;
                    
    }


    public static int sumOddNumbers(int[] array){
        int sum = 0;
        for(int number : array){
            if(number % 2 != 0)
                sum += number;
        return sum;
                    
    }

    public static int sumEvenNumbers(int[] array){
        int sum = 0;
        for(int number : array){
            if(number % 2 == 0)
                sum += number;
        return sum;
                    
    }



    public static String findMaximumAndMinimum(int[] array){
        int largest = array[0];
        int smallest = array[0];
        int[] newArray = new int[2];
        for(int index = 1; index <= array.length-1; index++){
            if(array[index] > largest) largest = array[index];
            if(array[index] < smallest) smallest = array[index];
        }
        newArray[0] = largest;
        newArray[1] = smallest;
        return Arrays.toString(newArray);               

    }



    public static int numberOfOddNumbers(int[] array){
        int count = 0;
        for(int number : array){
            if(number % 2 != 0)
                count++;
            }
        return count;
                    
    }


    public static int sumEvenNumbers(int[] array){
        int count = 0;
        for(int number : array){
            if(number % 2 == 0)
                count += 1;
        }
        return count;
                    
    }


    public static String getEvenNumbers(int[] array){
        
        int count = 0;
        for(int number : array){
            if(number % 2 == 0)
                count++;
        }


        int[] newArray = new int[count];
        int index = 0;


        for(int number : array){
            if(number % 2 == 0)
                newArray[index++] = number;
        }
         return Arrays.toString(newArray);  
                    
    }


    public static String getOddNumbers(int[] array){
        
        int count = 0;
        for(int number : array){
            if(number % 2 != 0)
                count++;
        }


        int[] newArray = new int[count];
        int index = 0;


        for(int number : array){
            if(number % 2 != 0)
                newArray[index++] = number;
        }
        return Arrays.toString(newArray);  
                    
    }

