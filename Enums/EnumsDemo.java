
import java.util.Scanner;

public class EnumsDemo {
    public static void main(String[] args){
        //Enums = (Enumerations) A special king of class that
        //         represents a fixed set of constants.
        //         They improve code readability and are easy to maintain.
        //         More efficient with switches when comparing Strings.
        Scanner scanner = new Scanner(System.in);
        System.out.print("Etner a day of the week : ");
        String response = scanner.nextLine().toUpperCase();
        Day day = Day.valueOf(response);
        // System.out.println(day);
        // System.out.println(day.getDayNumber());
        switch(day){
            case MONDAY,
                 TUESDAY,
                 WEDNESDAY,
                 THURSDAY,
                 FRIDAY -> System.out.println("It is a weekday");
            case SATURDAY,
                 SUNDAY -> System.out.println("It is a weekend");
        }
        scanner.close();
    }
}
