package ThreadDemo;

class Resource {

    synchronized void methodA(Resource r2) {
        System.out.println(Thread.currentThread().getName() + " locked Resource 1");

        try {
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println(Thread.currentThread().getName() + " waiting for Resource 2");
        r2.last();
    }

    synchronized void methodB(Resource r1) {
        System.out.println(Thread.currentThread().getName() + " locked Resource 2");

        try {
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println(Thread.currentThread().getName() + " waiting for Resource 1");
        r1.last();
    }

    synchronized void last() {
        System.out.println(Thread.currentThread().getName() + " is executing last()");
    }
}

public class DeadlockDemo {
    Resource r1 = new Resource();
    Resource r2 = new Resource();

    public static void main(String[] args) {
        DeadlockDemo d = new DeadlockDemo();

        Thread t1 = new Thread(() -> d.r1.methodA(d.r2), "Thread-1");
        Thread t2 = new Thread(() -> d.r2.methodB(d.r1), "Thread-2");

        t1.start();
        t2.start();
    }
}
