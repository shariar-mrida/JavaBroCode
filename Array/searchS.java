
import java.util.Scanner;

public class searchS {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] fruits = {"apple","orange","banana","coconut"};
        System.out.print("Enter a fruit to search for : ");
        String target = scanner.nextLine();
        boolean isFound = false;
        for(int i=0;i<fruits.length;i++){
            if(fruits[i].equals(target)){
                System.out.println("Number found at index : " + i);
                isFound=true;
                break;
            }
        }
        if(!isFound){
            System.out.println("Element couldn't be found.");
        }
        scanner.close();
    }
}
