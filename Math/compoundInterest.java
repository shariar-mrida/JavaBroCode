import java.util.Scanner;

public class compoundInterest {
    public static void main(String[] args){
       try(Scanner scanner = new Scanner(System.in)){
        double principal,rate,amount;
        int timesCompounded,years;
        System.out.print("Enter the principal amount : ");
        principal = scanner.nextDouble();
        System.out.print("Enter the interest rate(in %) : ");
        rate = scanner.nextDouble()/100;
        System.out.print("Enter the number of times compounded per year : ");
        timesCompounded = scanner.nextInt();
        System.out.print("Enter the number of year : ");
        years = scanner.nextInt();
        amount = principal*Math.pow(1+rate/timesCompounded,timesCompounded*years);
        System.out.println("The amount after " + years + " is : $" + amount);
       }
    }
}
