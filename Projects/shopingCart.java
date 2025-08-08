import java.util.Scanner;

public class shopingCart {
    public static void main(String[] args){
        try (Scanner scanner = new Scanner(System.in)){
            String item;
            double price;
            int quantity;
            char currency = '$';
            double total;
            System.out.print("What item you would like to buy : ");
            item = scanner.nextLine();
            System.out.print("What is the price for each? : ");
            price = scanner.nextDouble();
            System.out.print("How many would you like? : ");
            quantity = scanner.nextInt();
            total = price*quantity;
            System.out.println("\nYou have bought " + quantity + " " + item + "'s" );
            System.out.println("Your total is : " + currency + total);
        }
    }
}
