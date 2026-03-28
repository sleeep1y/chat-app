package uz.pdp.homework4_2;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class SafeCounter {

    private final Lock lock = new ReentrantLock();

    private int count = 0;

    public void increment() {
        lock.lock();
        try {
            count++;
        } finally {
            lock.unlock();
        }
    }

    public synchronized int getCount() {
        lock.lock();
        try {
            return count;
        } finally {
            lock.unlock();
        }
    }

    static void main() throws InterruptedException {

        SafeCounter safe = new SafeCounter();
        RaceConditionExample unsafe = new RaceConditionExample();

        Thread u1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) unsafe.increment();
        }, "Unsafe-1");

        Thread u2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) unsafe.increment();
        }, "Unsafe-2");

        Thread s1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) safe.increment();
        }, "Safe-1");

        Thread s2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) safe.increment();
        }, "Safe-2");

        u1.start();
        u2.start();
        s1.start();
        s2.start();

        u1.join();
        u2.join();
        s1.join();
        s2.join();

        System.out.println("=== Natijalar ===");
        System.out.println("Kutilgan          : 2000");
        System.out.println("Unsafe (race)     : " + unsafe.getCount()); // < 2000
        System.out.println("Safe (synchronized): " + safe.getCount());  // = 2000 ✅
    }
}

