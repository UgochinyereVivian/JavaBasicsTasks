import java.util.ArrayList;

public class GamesGalore{
    private static final java.util.Scanner scanner = new java.util.Scanner(System.in);

    public static void main(String...ugo){
            
        
    
    }


public static int calculateAverageOfPositiveNumbers(ArrayList<Integer> items){
    int total = 0;
    int average = 0;    
    int counterForPositiveNumbers = 0;   

    for(int index = 0; index <= item.size(); index++){
        if(item.get(index) % 2 == 0){
            total += item.get(index);
            counterForPositiveNumbers++;
        }
        average = total/counterForPositiveNumbers;
    }
    return average;
}


public static ArrayList<Integer> collectInput(){
    
    ArrayList<Integer> items = new ArrayList<Integer>();

    
    System.out.println("enter positive numbers and a negative number to stop");
    int input = scanner.nextInt();
    
    while(input > 0)
        item.add(input);
    
    return item;
}

public static String displayMesssage(){
    return "average is: ";
}



}
