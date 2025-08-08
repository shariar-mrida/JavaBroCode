import java.util.Scanner;

public class ExceptionsDemo{
    public static void main(String[] args){
        //Exception = An event that interrupts the normal flow of a program
        //            (Dividing by zero, file not found, mismatch imput type)
        //            Sourround any dangerous code with a try{} block
        //            try{}, catch{}, finally{}
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter a number : ");
            int number = scanner.nextInt();
            System.out.println(number);
            // System.out.println(1/0);
        // } catch (ArithmeticException e) {
        //     System.out.println("You can't divide by zero!");
        // }catch (InputMismatchException e) {
        //     System.out.println("You can't enter anything but number!");
        }catch (Exception e) {//catchs all kind of exception.
            System.out.println("Something went wrong!");
        }finally{
            scanner.close();
            System.out.println("This always executes!");
        }
    }
}