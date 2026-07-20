
import java.util.Scanner;

public class StudentGradeMiniVersion{

    public static void main(String...ugo){

        Scanner scanner = new Scanner(System.in);

        String name;
        String grade;
        int countForAStudents = 0;
        int countForBStudents = 0;
        int countForCStudents = 0;
        int countForDStudents = 0;
        int countForFStudents = 0;
        int AttemptedinvalidInput = 0;

        int totalScore = 0;        


        System.out.println("enter number of student");
        int numberOfStudents = scanner.nextInt();
        


        for(int count = 1; count <= numberOfStudents; count++){


            System.out.println("-------------------------------------------------------");
            System.out.printf("Class daddy🌹️, enter name of Student %d\n", count);
            name = scanner.next();

            System.out.printf("\nname of student %d is = %s\n", count, name);












            System.out.println();

            System.out.printf("Enter %s's grade: ", name);
            grade = scanner.nextLine();
            System.out.println();
            

            while(!grade.equalsIgnoreCase("A")&& !grade.equalsIgnoreCase("B")&&!grade.equalsIgnoreCase("C") && !grade.equalsIgnoreCase("D") && !grade.equalsIgnoreCase("F")){

                 System.out.println("INVALID GRADE 😤️ grade must fall within A - D only");
                 System.out.println(name + " Enter your grade: ");

                 grade = scanner.nextLine();
                 System.out.println();

                AttemptedinvalidInput++;

            }


            switch(grade.toUpperCase){
                case "A": 
                    System.out.printf("%s's  remark is Excellent\n", name);
                    countForAStudents++;
                    totalScore += grade;
                    }
                    

                case "B":
                    System.out.printf("%s's  remark is Excellent\n", name);
                    countForBStudents++;
                    totalScore += grade;
                    break;
                    

                case "C":
                    System.out.printf("%s's remark is good\n", name);
                    countForCStudents++;
                    totalScore += pointForC;
                    break;

                case "D":
                    System.out.printf("%s's  remark is pass\n", name);
                    countForDStudents++;
                    totalScore += pointForD;
                    break;

                case "F":
                    System.out.printf("%s remark is fail\n", name);
                    countForFStudents++;
                    totalScore += pointForF;
                    break;

            
            System.out.println();
            

         
        }


        System.out.println("@@@@@@@@@@@@@@@@ STUDENT GRADE SUMMARY @@@@@@@@@@@@@@@@");

        System.out.println("-------------------------------------------------------");

        System.out.printf("number of students that scored an A is = %5d\nnumber of students that scored a B is = %6d\n",countForAStudents, countForBStudents);

        System.out.println("-------------------------------------------------------");


        System.out.println("TOTAL SCORE = " + totalScore);

       


    }
    
}
