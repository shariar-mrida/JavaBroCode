

public class inheritance{
    public static void main(String[] args){
       //Inheritance = One classs inherits the attributes and methods
       //              form another class.
       //              child<-Parents<-Grandparent
       Dog dog = new Dog();
       Cat cat = new Cat();
       Plant plant = new Plant();
       System.out.println(dog.isAlive);
       System.out.println(cat.isAlive);
       dog.eat();
       cat.eat();
       System.out.println(dog.lives);
       System.out.println(cat.lives);
       dog.speak();
       cat.speak();
       System.out.println(plant.isAlive);
       plant.photosynthesis();
    }
}