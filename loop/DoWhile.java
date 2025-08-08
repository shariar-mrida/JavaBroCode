import java.util.Scanner;

public class DoWhile {
    public static void main(String[] args){
        try(Scanner scanner = new Scanner(System.in)){
            int num=0;
            do { 
                System.out.print("Enter a number between 1-10 : ");
                num = scanner.nextInt();
            } while (num<0||num>10);
            System.out.println("You picked " + num);
        }
    }
}
