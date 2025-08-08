public class GettersAndSettersDemo{
    public static void main(String[] args){
        // They help protect object data and add rules for accessing or modifying them.
        // GETTERS = Methods that make a field READABLE.
        // SETTERs = Methods that make a field WRITEABLE.
        Car car = new Car("Charger", "Yellow", 10000);
        //car.color="Blue";//doesn't work because it's a private 
        // System.out.println(car.color+" "+car.model+" "+car.price);
        car.setColor("Blue");
        car.setPrice(10000);
        System.out.println(car.getColor()+" "+car.getModel()+" "+car.getPrice());
    }
}