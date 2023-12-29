package a_lambda_function_interface;

public class ThreadDemo {
    public static void main(String[] args) {

        //First Thread: Thread - John
        Runnable thread1 = ()->{
          //this is the body of thread
          //stuff that you want to do with thread
            for (int i = 1; i <= 10; i++) {
                System.out.println("Value of i is:"+i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }
        };

        Thread t = new Thread(thread1);
        t.setName("JOHN");
        t.start();

        Runnable t2 = ()->{
            for (int i = 1; i <= 10 ; i++) {
                System.out.println(i*2);
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        Thread t22 = new Thread(t2);
        t22.start();

    }
}
