import java.util.Scanner;

public class ractangleScanner {
    public static void main(String[] args){
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter length : ");
            double length = scanner.nextDouble();
            System.out.print("Enter width : ");
            double width = scanner.nextDouble();
            double area = length * width;
            System.out.println("The area is : " + area);
        }
    }
}
