package ThreadDemo;

class Shared{
    boolean ready = false;

    synchronized void produced(){
        while (ready){
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }
        System.out.println("produced!");
        ready = true;
        notify();
    }

    synchronized void consumed(){
        while(!ready){
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }
        System.out.println("Consumed!");
        ready = false;
        notify();

    }

}

public class CommunicationDemo {
    public static void main(String[] args) {

        Shared s = new Shared();

        Thread producer = new Thread(()->{
            for (int i = 1; i <=3 ; i++) {
                s.produced();
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread consumer = new Thread(()->{
            for (int i = 1; i <=3 ; i++) {
                s.consumed();
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        producer.start();
        consumer.start();
    }

}
