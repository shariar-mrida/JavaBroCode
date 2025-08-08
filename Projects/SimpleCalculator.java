import java.util.Scanner;
public class SimpleCalculator {
    public static void main(String[] args){
        try(Scanner scanner = new Scanner(System.in)){
            double num1,num2,result=0;
            char operator;
            System.out.print("Enter the first number : ");
            num1 = scanner.nextDouble();
            System.out.print("Enter an operator : ");
            operator = scanner.next().charAt(0);
            System.out.print("Enter the second number : ");
            num2 = scanner.nextDouble();
            switch(operator){
                case '+' -> result = num1 + num2;
                case '-' -> result = num1 - num2;
                case '*' -> result = num1 * num2;
                case '/' -> result = num1 / num2;
                case '%' -> result = num1 % num2;
                case '^' -> result = Math.pow(num1,num2);
                default -> {System.out.println("Invalid operator.");
                            return;
                        }
            }
            System.out.println(result);
        }
    }
}
