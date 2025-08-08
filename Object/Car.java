

public class Car {
    String make ="Ferrari";
    String model ="SF90XX";
    int year = 2025;
    double price = 750000;
    boolean isRunning = false;
    void start(){
        isRunning=true;
        System.out.println("You started the engine");
    }
    void stop(){
        isRunning = false;
        System.out.println("You stoped the engine");
    }
    void drive(){
        System.out.println("You are driving "+ model);
    }
    void brake(){
        System.out.println("You braked the "+ model);
    }
}
