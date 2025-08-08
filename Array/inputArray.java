import java.util.Arrays;
import java.util.Scanner;

public class inputArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("What # of food do you want : ");
        int size = scanner.nextInt();
        String[] foods = new String[size];
        for(int i=0;i<foods.length;i++){
            System.out.print("Enter a food : ");
            foods[i]=scanner.nextLine();
        }
        Arrays.sort(foods);
        for(String food: foods){
            System.out.println(food);
        }
        scanner.close();
    }
}
