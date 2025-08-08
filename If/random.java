import java.util.Random;

public class random{
    public static void main(String[] args){
        Random random = new Random();
        int number1;//or any another data type even boolean
        int number2;
        int number3;
        number1 = random.nextInt(1,6);
        number2 = random.nextInt(1,6);
        number3 = random.nextInt(1,6);
        System.out.println(number1+"\n"+number2+"\n"+number3);
    }
}
