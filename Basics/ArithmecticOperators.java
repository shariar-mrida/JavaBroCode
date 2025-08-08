import java.util.Scanner;

public class ArithmecticOperators {
    public static void main(String[] args){
        try(Scanner scanner = new Scanner(System.in)){
            int x;
            int y;
            int z;// double for decimal portion
            System.out.print("Enter the first number : ");
            x = scanner.nextInt();
            System.out.print("Enter the second number : ");
            y = scanner.nextInt();
            z=x+y;
            // z=x-y; 
            // z=x*y;
            // z=x/y;
            // z=x%y;
            // x+=y;
            // x-=y;
            // x*=y;
            // x/=y;
            // x%=y;
            //x++;
            //x--;  //order of operations[pemdas]
            System.out.println("\nAddition of x and y is : "+z);
        }
    }
}
