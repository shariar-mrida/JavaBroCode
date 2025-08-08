
import java.util.Scanner;

public class IfStatement {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int age;
            String name;
            boolean isStudent;

            System.out.print("Enter your name : ");
            name = scanner.nextLine();
            System.out.print("Enter age : ");
            age = scanner.nextInt();
            System.out.print("Are you a student(true/false) : ");
            isStudent = scanner.nextBoolean();

            if (name.isEmpty()) {
                System.out.println("You didn't entered a name!");
            } else {
                System.out.println("Hello " + name + "!");
            }

            if (age >= 65) {
                System.out.println("You are a senior.");
            } else if (age >= 18) {
                System.out.println("You are an adult.");
            } else if (age < 0) {
                System.out.println("You haven't born yet.");
            } else if (age == 0) {
                System.out.println("You are a baby.");
            } else {
                System.out.println("You are a child.");
            }

            if(isStudent){
                System.out.println("You are a student.");
            }
            else{
                System.out.println("You are not a student.");
            }
        }
    }
}
