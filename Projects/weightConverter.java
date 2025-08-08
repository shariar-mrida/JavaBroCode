import java.util.Scanner;

public class weightConverter {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int opt;
            System.out.println("Options");
            System.out.println("Press 1 for lbs to kg");
            System.out.println("Press 2 for kg to lbs");
            System.out.print("Choose option : ");
            opt = scanner.nextInt();
            double kg, lbs;
            switch (opt) {
                case 1:
                    System.out.print("Enter weight in lbs : ");
                    lbs = scanner.nextDouble();
                    kg = lbs * 0.453592;
                    System.out.println(lbs + " lbs in in kg is : " + kg);
                    break;
                case 2:
                    System.out.print("Enter weight in kg : ");
                    kg = scanner.nextDouble();
                    lbs = kg * 2.20462;
                    System.out.println(kg + " kg in in lbs is : " + lbs);
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1 or 2.");
                    break;
            }

        }
    }
}
