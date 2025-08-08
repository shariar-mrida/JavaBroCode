import java.util.Scanner;

public class Geometry {
    public static void main(String[] args){
        try (Scanner scanner = new Scanner(System.in)){
            double radius;
            System.out.print("Enter the radius : ");
            radius = scanner.nextDouble();
            double circumference,area,volume;
            circumference = 2 * Math.PI * radius;
            area = Math.PI * Math.pow(radius,2);
            volume = 4.0/3.0*Math.PI*Math.pow(radius,3);
            System.out.printf("Area : %f cm\nCircumference : %fcm\nVolume : %fcm", area,circumference,volume);
        }
    }
}
