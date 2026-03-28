package uz.pdp.homework4_2;

public class DeadlockExample {

    private static final Object lockA = new Object();
    private static final Object lockB = new Object();

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {

            synchronized (lockA) {
                System.out.println("Thread-1 → lockA oldi, lockB kutmoqda...");

                try { Thread.sleep(100); } catch (InterruptedException e) {}

                synchronized (lockB) {
                    System.out.println("Thread-1 → lockB oldi ✅");
                }
            }

        }, "Thread-1");

        Thread t2 = new Thread(() -> {

            synchronized (lockB) {
                System.out.println("Thread-2 → lockB oldi, lockA kutmoqda...");

                try { Thread.sleep(100); } catch (InterruptedException e) {}

                synchronized (lockA) {
                    System.out.println("Thread-2 → lockA oldi ✅");
                }
            }

        }, "Thread-2");

        t1.start();
        t2.start();

        System.out.println("Dastur ishga tushdi — deadlock kutilmoqda...");
    }
}