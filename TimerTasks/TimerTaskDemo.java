import java.util.Timer;
import java.util.TimerTask;

public class TimerTaskDemo{
    public static void main(String[] args){
        //Timer = Class that schedules task at specific times or periodically
        //        Useful for: sending notifications, schedule updates, repetitive actions
        
        //TimerTask = Represents the task taht will be executed by the Timer
        //            You will extend the TimerTask class to define your task
        //            Create a subclass of TimerTask and @Override run()

        Timer timer = new Timer();
        TimerTask task = new TimerTask(){
            int count =3;
            @Override
            public void run(){
                System.out.println("Hello!");
                count--;
                if(count<=0){
                    System.out.println("Task Complete!");
                    timer.cancel();
                }
            }
        };
        timer.schedule(task,0,1000);//atleast two args
        
    }
}