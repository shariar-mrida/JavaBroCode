import java.util.ArrayList;
import java.util.Collections;

public class ArrayListsDemo{
    public static void main(String[] args){
        // ArrayLists = A resizeable array that stores bojects (autoboxing).
        //              Arrays are fixed in size, but ArrayLists can change.

        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Coconut");
        // fruits.remove(0);
        // fruits.set(0,"Pinapple");
        // System.out.println(fruits.get(0));
        // System.out.println(fruits.size());
        Collections.sort(fruits);
        Collections.sort(list);

        list.add(3);
        list.add(1);
        list.add(2);

        System.out.println(list);
        System.out.println(fruits);

    }
}