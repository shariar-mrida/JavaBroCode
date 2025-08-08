import java.util.Scanner;

public class RuntimePolymorphismDemo{
    public static void main(String[] args){
        //Runtime polymorphism = When the method that gets executed is decided
        //                       at runtime bsed on the acutal type of the object.
        Scanner scanner = new Scanner(System.in);
        Animal animal;
        System.out.print("Would you like a dog or a cat? (1.Dog 2.Cat) : ");
        int choice = scanner.nextInt();
        if(choice == 1){
            animal = new Dog();
            animal.speak();
        }
        else if(choice == 2){
            animal = new Cat();
            animal.speak();
        }
        else{
            System.out.println("Wrong choice!");
        }
    }
}