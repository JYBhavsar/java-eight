package c_method_references;

import java.time.LocalDateTime;

public class Stuff {

    public  static  void doStuff(){
        System.out.println("I am doing task");
        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println(dateTime);
    }

    public static void threadTask(){
        for (int i = 1; i <= 10; i++) {
            System.out.println(i*2);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }
    }

    public void printNumber(){
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }
    }

}
