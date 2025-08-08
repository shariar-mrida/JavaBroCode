public class toString{
    public static void main(String[] args){
        //.toString()=Method inherited from the Object class
        //            Used to return a string representation of an object
        //            By default, it return a has code as a unique identifier
        //            It can be overridden to provide meaningfull details
        Car car1 = new Car("Ford", "Mustang",2025,"Red");
        Car car2 = new Car("Chevrolet","Corvette",2026,"Blue");
        // System.out.println(car.color+" "+car.year+" "+car.make+" "+car.model);
        System.out.println(car1);
        System.out.println(car2);
    }
}