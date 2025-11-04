package ThreadDemo;

class MYThread extends Thread{

    public MYThread(String name){
        super(name);
    }


    @Override
    public void run() {
        for (int i = 1; i <= 5 ; i++) {
            System.out.println(getName()+" is running.. count "+ i);
            try {
                Thread.sleep(500);
            }
            catch (Exception e) {
                System.out.println(getName() + " interrupted");
                e.printStackTrace();
            }
        }

        System.out.println(getName()+" has finished executing");
    }
}

public class ExtendThreadDemo {
    public static void main(String[] args) {

        MYThread myThread = new MYThread("MyThread1");
        MYThread myThread2 = new MYThread("MyThread2");

        //strat
        myThread.start();
        myThread2.start();

        //mian thread msg
        System.out.println("main thread has running");

        try {
            myThread.join();
            myThread2.join();
        }
        catch (Exception e) {
            System.out.println("main thread has interrupted");
            e.printStackTrace();
        }

        System.out.println("main thread has finished");

    }

}
