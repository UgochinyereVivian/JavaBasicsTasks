public class LoopTask{
    
    public static void main(String...ugo){

  
        int counter = 1;
        int counterTwo = 50;
        int squareMultiplier = 1;
        int cubeMultiplier = 1;
        int multiplierNine = 9;
          int counterFourteen = 20;
          int counterSixteen = 1;
          int counterSeventeen = 30;
          int sumForNumberNine = 0;
          int sumForNumberNinteen = 0;


    //question 1
    System.out.println("QUESTION ONE");

        while (counter <= 50){
            System.out.printf("%d, ", counter);
            counter++;
        }

         System.out.println();
         System.out.println();

 
   //question 2
    System.out.println("QUESTION TWO");

        while(counterTwo != 0){
                System.out.printf("%d, ", counterTwo);
            counterTwo--;
        }

        System.out.println();
        System.out.println();

        
   //question 3
   System.out.println("QUESTION THREE");

        for(int counterThree = 1; counterThree <= 100; counterThree++)
            if(counterThree % 2 == 0){
                System.out.printf("%d, ",counterThree);
              
            }

        System.out.println();
        System.out.println();


   //question 4
   System.out.println("QUESTION FOUR");

        for(int counterFour = 1; counterFour <= 100; counterFour++){
            if(counterFour % 2 != 0){
                System.out.printf("%d, ",counterFour);

            }
        }
        
         System.out.println();
         System.out.println();

    //question 5
    System.out.println("QUESTION FIVE");

        for(int counterFive = 1; counterFive <= 100; counterFive++){
            if(counterFive % 5 == 0)
                System.out.printf("%d, ",counterFive);


        }
        
        System.out.println();
        System.out.println();



     //question 6
    System.out.println("QUESTION SIX");

      for(int counterSix = 1; counterSix <= 20; counterSix++){
//             while(squareMultiplier <= 2){
                    counterSix *= counterSix;  
                    squareMultiplier++;         
//              }
             System.out.printf("%d, ",counterSix); 

     }
    
    
     System.out.println();
     System.out.println();


     //question 7
    System.out.println("QUESTION SEVEN");

     for(int counterSeven = 1; counterSeven <= 20; counterSeven++){
            int square = counterSeven * counterSeven;
                    
                int cube = counterSeven * square;
                System.out.printf("%d, ",cube);
                square = 0;
            
      }


     System.out.println();
     System.out.println();
    

     //question 8
     System.out.println("QUESTION EIGHT");

     for(int counterNine = 1; counterNine <= 20; counterNine++){
                counterNine += counterNine;
                System.out.printf("%d, ",counterNine);

     }
     System.out.println();
     System.out.println();  
     
     //question 9
    System.out.println("QUESTION NINE");

     for(int counterNine = 1; counterNine <= 20; counterNine++){
                sumForNumberNine += counterNine;

     }
       System.out.printf("sum of numbers from 1 - 50 is = %d, ",sumForNumberNine);

    System.out.println();  
    System.out.println();  


     //question 10
    System.out.println("QUESTION TEN");

     for(int counterTen = 1; counterTen <= 20; counterTen++){
               int multipliedNumbers =  multiplierNine * counterTen;
                System.out.print("9 * " + counterTen + " = ");
                System.out.print(multipliedNumbers);
                System.out.println();

     }
     System.out.println(); 
     System.out.println();


      //question 11
     System.out.println("QUESTION ELEVEN");

        for(int counterEleven = 1; counterEleven <= 100; counterEleven++){
            if(counterEleven % 5 == 0 && counterEleven % 3 == 0 ){
                System.out.println(counterEleven);

            }

        }


    //question 12
    System.out.println("QUESTION TWELVE");
        for(int counterTwelve = 1; counterTwelve <= 100; counterTwelve++){
            if(counterTwelve % 4 == 0)
                continue;
            
            else
                System.out.printf("%d, ", counterTwelve);

            
        }
        
         System.out.println();
         System.out.println();


     //question 13
    System.out.println("QUESTION THIRTEEN");

        for(int counterThirteen = 1; counterThirteen <= 100; counterThirteen++){
            if(counterThirteen % 7 == 0)
                 System.out.printf("%d, ", counterThirteen);

         } 
        System.out.println();
        System.out.println();

      //question 14
      System.out.println("QUESTION FOURTEEN");

         while(counterFourteen != 0){
                System.out.printf("%d, ", counterFourteen);
            counterFourteen--;
        }

        System.out.println();
        System.out.println();


      //question 16
        System.out.println("QUESTION SIXTEEEN");

         while (counterSixteen <= 20){
            System.out.printf("%d, ", counterSixteen);
            counterSixteen++;
        }
       

        System.out.println();
        System.out.println();  
    
      //question 17
     System.out.println("QUESTION SEVENTEEN");

        while(counterSeventeen != 0){
                System.out.printf("%d, ", counterSeventeen);
            counterSeventeen--;
        }

        System.out.println();
        System.out.println();
        
         
       //question 18
    System.out.println("QUESTION EIGHTEEN");

           for(int counterEighteen = 2; counterEighteen <= 50; counterEighteen++)
            if(counterEighteen % 2 == 0)
                System.out.printf("%d, ",counterEighteen);
              
            

        System.out.println();
        System.out.println();  


      //question 19
    System.out.println("QUESTION NINTEEN");
            
          for(int counterNinteen = 1; counterNinteen <= 30; counterNinteen++){
                sumForNumberNinteen += counterNinteen;
                
          }
          System.out.printf("sum of numbers from 1 - 50 is = %d, ",sumForNumberNinteen);


     System.out.println();
     System.out.println();  
       

    }

}


