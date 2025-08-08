import java.util.Scanner;

public class ScannerExample {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) { // try-with-resources
            System.out.print("Enter your name : ");
            String name = scanner.nextLine(); // nextLine reads spaces, next doesn't
            System.out.print("Enter your age : ");
            int age = scanner.nextInt();
            scanner.nextLine(); // clears input buffer
            System.out.println("Entered name is : " + name + "\nEntered age is : " + age);
        } // scanner is automatically closed here
    }
}
