import java.util.Arrays;

public class array{
    public static void main(String[] args){
        String[] fruits = {"apple","orange","banana","coconut"};
        // int numOfFruits = fruits.length;
        // System.out.println(fruits[0]);
        // System.out.println(numOfFruits);
        // for(int i=0;i<fruits.length;i++){
        //     System.out.println(fruits[i]);
        // }
        Arrays.fill(fruits,"pineapple");
        Arrays.sort(fruits);
        for(String fruit : fruits){
            System.out.println(fruit);
        }
    }
}