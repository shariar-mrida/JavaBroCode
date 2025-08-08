import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args){
        try(Scanner scanner = new Scanner(System.in)){
            double temp,newTemp;
            String unit;
            System.out.print("Enter temperature : ");
            temp = scanner.nextDouble();
            System.out.print("Convert to celsius or Farenheit? ( C or F) : ");
            unit = scanner.next().toUpperCase();
            newTemp = (unit.equals("C"))?(temp-32)*5/9: (temp*9/5.0)+32;
            System.out.printf("%.1f%s",newTemp,unit);
        }
    }
}
