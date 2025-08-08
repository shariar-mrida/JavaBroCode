import java.util.Scanner;

public class ForLoops {

    public static void main(String[] args) throws InterruptedException {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("How many seconds to countdown from? : ");
            int max = scanner.nextInt();
            for (int i = max; i > 0; i--) {
                System.out.println(i);
                Thread.sleep(1000);
            }
            System.out.println("Time is finised.");
        }
    }
}
