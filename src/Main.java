import java.util.Timer;
import java.util.TimerTask;

public class Main {
    public static void main(String[] args){

        //timer = Class that schedule tasks at specific times or periodically
        //      Useful for: sending notifications, scheduled updates, repetitive actions

        //TimerTask = Represents the task that will be executed by the Timer
        //          You will extend the TimerTask class to define you task
        //          Create a subclass of TimerTask and @Override run()


        //creating a timer
        Timer timer = new Timer();
        //Need timertask
        TimerTask task = new TimerTask() { // need to creat the anonymous class

            int count = 3;

            @Override
            public void run() {
                System.out.println("Hello!");
                count--;
                if(count <= 0){
                    System.out.println("Task complete");
                    timer.cancel();
                }

            }
        };
        //I would like to print hello after 3 seconds
     //   timer.schedule(task, 3000); // after 3000 milliseconds , DO your task!
        timer.schedule(task, 0,3000);//add delay

    }
}
