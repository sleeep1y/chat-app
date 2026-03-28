package uz.pdp.forLesson.homework4_3;

import java.util.concurrent.atomic.AtomicLong;

public class second {

    static void main() throws InterruptedException {

        UnsafeCounter unsafeCounter = new UnsafeCounter();
        SafeCounter safeCounter = new SafeCounter();

        Runnable unsafe = () -> {
            for (int i = 0; i < 10000; i++) {
                unsafeCounter.increment();
            }
        };

        Runnable safety = () -> {
            for (int i = 0; i < 10000; i++) {
                safeCounter.increment();
            }
        };
        Thread t1 = new Thread(unsafe, "Unsafe-1");
        Thread t2 = new Thread(unsafe, "Unsafe-2");
        Thread t3 = new Thread(safety,   "Safe-1");
        Thread t4 = new Thread(safety,   "Safe-2");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t1.join();
        t2.join();
        t3.join();
        t4.join();

        System.out.println("Kutilgan      : 20000");
        System.out.println("Unsafe (race) : " + unsafeCounter.getCount());
        System.out.println("Safe (atomic) : " + safeCounter.getCount());
    }
}

class UnsafeCounter {
    private long count = 0;

    public void increment() {
        count++;
    }

    public long getCount() {
        return count;
    }
}

class SafeCounter {
    private AtomicLong  count = new AtomicLong();

    public void increment() {
        count.incrementAndGet();
    }

    public long getCount() {
        return count.get();
    }
}
