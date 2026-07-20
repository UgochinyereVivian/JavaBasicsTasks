import java.util.ArrayList;

public class GamesGalore2{
    private static final java.util.Scanner scanner = new java.util.Scanner(System.in);
    
    public static void main(String...ugo){
        System.out.println(returnCorrespondingNumberForAlphabet());


    }

public static int returnCorrespondingNumberForAlphabet(){
    System.out.println("enter an alphabet and i will return its designated number");
    char userInput = Character.toUpperCase(scanner.next().charAt(0));

    while(userInput != 'A')
           userInput = scanner.next().charAt(0); 
    
    switch(userInput){

         case'A','B','C' : return 2;
         case'D','E','F' : return 3;
//         case'G','H','I' -> return 2;
//         case'J','K','L' -> return 2;
//         case'M','N','O' -> return 2;
//         case'P','Q','R','S' -> return 2;
//         case'T','U','V' -> return 2;
         case'W','X','Y','Z' : System.out.println("9");

    }
    return 9;
}

}
