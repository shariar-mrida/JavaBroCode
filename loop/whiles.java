import java.util.Scanner;

public class whiles{
    public static void main(String[] args){
        // while loop = repeat some code forever untill some condition is true
        try(Scanner scanner = new Scanner(System.in)){
            String name="";
            while(name.isEmpty()){
                System.out.print("Enter your name : ");
                name = scanner.nextLine();
            }
            System.out.println("Hello "+name);
        }
    }
}