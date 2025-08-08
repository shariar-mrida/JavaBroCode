
public class Method {

    public static void main(String[] args) {
        // method = a block of reusable code that is executed when called()
        String name = "Bro Code!";
        int hour = 12;
        greet(name,hour);
        double result = square(3);
        System.out.println(result);
        String fullName = getFullName("Bro","Code");
        System.out.println(fullName);
        int age =21;
        if(ageCheck(age)){
            System.out.println("You may sign up!");
        }
        else{
            System.out.println("You must be 18 plus to sign up!");
        }
    }
    static void greet(String name,int hour){
        System.out.println("Hello! "+name);
        System.out.println("How are you?");
        System.out.println("All GOOD? Learing a "+hour+"hour code.");
    }
    static double square(double number){
        return number*number;
    }
    static String getFullName(String first, String last){
        return first+ " "+ last;
    }
    static boolean ageCheck(int age){
        return age>=18;
        // if(age>=18){
        //     return true;
        // }
        // else{
        //     return false;
        // }
    }
}
