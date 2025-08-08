import java.util.Scanner;

public class username {
    public static void main(String[] args){
        try(Scanner scanner = new Scanner(System.in)){
            System.out.print("Enter your username : ");
            String username = scanner.nextLine();
            if(username.length()<4 || username.length()>12){
                System.out.println("Username must be between 4-12 characters.");
            }
            else if(username.contains(" ") || username.contains("_")){
                System.out.println("Username must not contain spaces or underscore.");
            }
            else{
                System.out.println("Welcome " + username);
            }
        }
    }
}
