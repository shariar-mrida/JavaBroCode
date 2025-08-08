
import java.util.Scanner;

public class Maths {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            double a, b, c;
            System.out.print("Enter length of side a : ");
            a = scanner.nextDouble();
            System.out.print("Enter length of side b : ");
            b = scanner.nextDouble();
            c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
            System.out.println("the hypotenuse is (side c) : " + c);
            scanner.close();
        }
    }
}
