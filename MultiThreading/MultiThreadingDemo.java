public class MultiThreadingDemo{
    public static void main(String[] args){
        //Multithreading = Enables a program to run multiple threads concurrently
        //                 (Thread = A set of insturctions that run independently)
        //                 Useful for backgroud tasks or time consuming  operation
        // MyRunnable myRunnable = new MyRunnable();
        // Thread thread = new Thread(myRunnable);
        Thread thread1 = new Thread(new MyRunnable("ping"));
        Thread thread2 = new Thread(new MyRunnable("pong"));
        System.out.println("game start!");
        thread1.start();
        thread2.start();
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
        }
        System.out.println("game over!");
    }
}