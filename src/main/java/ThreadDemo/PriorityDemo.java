package ThreadDemo;



public class PriorityDemo extends Thread {

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName()+" Priority "+ getPriority());
    }


    public static void main(String[] args) {

        PriorityDemo p1 = new PriorityDemo();
        PriorityDemo p2 = new PriorityDemo();
        PriorityDemo p3 = new PriorityDemo();

        p1.setPriority(MIN_PRIORITY);
        p2.setPriority(NORM_PRIORITY);
        p3.setPriority(MAX_PRIORITY);

        p1.start();
        p2.start();
        p3.start();

    }


}
