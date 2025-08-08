public class abstructions{
    public static void main(String[] args){
        //abstract = Used to define abstract classes and mehtods.
        //           Abstraction is the process of hiding implementation details
        //           and showing only the essential features
        //           Abstract classes CAN'T be instantiated directly
        //           Can contain 'abastract' methods (which must be implemented)
        //           Can contain 'Concreate' methods (which are inherited)
        
        //here we can't create shape object

        Circle circle = new Circle(3);
        Triangle triangle = new Triangle(4,5);
        Rectangle rectangle = new Rectangle(6,7);
        System.out.println(circle.area());
        System.out.println(triangle.area());
        System.out.println(rectangle.area());
    }
}