import java.util.Random;
import java.util.Scanner;

public class NumberGuessing {
    public static void main(String[] args){
        Random random = new Random();
        try(Scanner scanner = new Scanner(System.in)){
            int guess,attempts=0;
            int randomNumber = random.nextInt(1,11);// 1 to 10
            System.out.println("Number Guessing Game.");
            System.out.println("Guess a number between 1-10:");
            do { 
                System.out.print("Enter a guess : ");
                guess = scanner.nextInt();
                attempts++;
                if(guess>randomNumber){
                    System.out.println("Your guess is too high. Try again!");
                }
                else if(guess<randomNumber){
                    System.out.println("Your guess is too low. Try again!");
                }
                else{
                    System.out.println("Your guess is correct.");
                    System.out.println("# of attemps: "+ attempts);
                }
            } while (guess!=randomNumber);
        }
    }
}
