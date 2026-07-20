

public class ControlStructureApp {


    public static void main(String... ugo) {


        System.out.println(determine_ticket_eligibility(19));
        System.out.println(find_largest(6, 7, 4));
        System.out.println(divide(3, 0));
        System.out.println(isVowel_or_isConsonant('b'));
        System.out.println(discount_eligibility(1000, "Yes"));
        runway_length(25.5f, 3.5f);
        print_table();
        System.out.println("Cost of driving is $" + String.format("%.2f", driving_cost(150.5, 32.5, 4)));
        System.out.println(calculate_bmi(70, 1.75));
        System.out.println(find_quadrant(2, -3));
    }




    public static String determine_ticket_eligibility(int age) {
        if (age < 5) return "free";
        else if (age >= 5 && age <= 12) return "$5";
        else if (age >= 13 && age <= 64) return "$12";
        else return "$8";
    }




    public static int find_largest(int first_integer, int second_integer, int third_integer) {
        int largest = first_integer;
        if (second_integer > largest && second_integer > third_integer) largest = second_integer;
        if (third_integer > largest && third_integer > second_integer) largest = third_integer;
        return largest;
    }





    public static String divide(int first_integer, int second_integer) {
        if (second_integer == 0) return "cannot divide by zero";
        return String.valueOf(first_integer / second_integer);
    }





    public static String isVowel_or_isConsonant(char letter) {
        char ch = Character.toLowerCase(letter);
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            return "Vowel";
        }
        return "Consonant";
    }





    public static String discount_eligibility(double amount, String coupon) {
        if (amount > 500 && coupon.equalsIgnoreCase("Yes")) {
            return "Eligible for 20% discount";
        }
        return "Not eligible";
    }





    public static void runway_length(float speed, float acceleration) {
        double length = Math.pow(speed, 2) / (2 * acceleration);
        System.out.printf("The minimum runway length is %.2f%n", length);
    }





    public static void print_table() {
        System.out.println("a\tb\tpow(a, b)");
        for (int a = 1; a <= 6; a++) {
            int b = a + 1;
            System.out.printf("%d\t%d\t%.2f%n", a, b, Math.pow(a, b));
        }
    }





    public static double driving_cost(double distance, double miles_per_gallon, int price_per_gallon) {
        return (distance / miles_per_gallon) * price_per_gallon;
    }

    public static String calculate_bmi(double weight_in_kg, double height_in_meters) {
        double bmi = weight_in_kg / (height_in_meters * height_in_meters);
        if (bmi < 18.5) return "underweight";
        else if (bmi <= 24.9) return "normal";
        else if (bmi <= 29.9) return "overweight";
        else return "obese";
    }




    public static String find_quadrant(int x, int y) {
        if (x > 0 && y > 0) return "Q1";
        else if (x < 0 && y > 0) return "Q2";
        else if (x < 0 && y < 0) return "Q3";
        else if (x > 0 && y < 0) return "Q4";
        else if (x == 0 && y == 0) return "origin";
        else if (y == 0) return "X-axis";
        else return "Y-axis";
    }
}





}
