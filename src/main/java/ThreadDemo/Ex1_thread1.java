package ThreadDemo;

class A implements Runnable{
    @Override
    public void run() {
       for (int i = 1; i <= 10; i++) {
           System.out.println(Thread.currentThread().getName()+" : "+i);
       }
    }
}

class B implements Runnable{
    @Override
    public void run() {
        for (char i = 'A'; i <= 'J'; i++) {
            System.out.println(Thread.currentThread().getName()+" : "+i);
        }
    }
}

public class Ex1_thread1 {
    public static void main(String[] args) throws InterruptedException {
        A a = new A();
        B b = new B();

        Thread t1 = new Thread(a, "Thread-1");
        Thread t2 = new Thread(b,"Thread-2");

        t1.start();
        t1.join();
        t1.start();

    }
}
