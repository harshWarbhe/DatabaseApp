package ThreadDemo;

class MyRunnable implements Runnable  {
    private String name;

    public MyRunnable(String name){
        this.name=name;
    }


    @Override
    public void run() {
        for (int i = 1; i <= 5 ; i++) {
            System.out.println(name+" is running.. count "+ i);

            try {
                //Thread.sleep(500);
            }
            catch (Exception e) {
                System.out.println(name + " interrupted");
                e.printStackTrace();
            }
        }

        System.out.println(name+" has finished executing");
    }
}

public class RunnableThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        MyRunnable r1 = new MyRunnable("Thread1");
        MyRunnable r2 = new MyRunnable("Thread2");

        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);

        t1.start();
        t1.join();
        t2.start();
    }
}
