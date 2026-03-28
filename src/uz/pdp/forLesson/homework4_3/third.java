package uz.pdp.forLesson.homework4_3;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class third {

    public static void main(String[] args) throws InterruptedException {

        UnsafeMap unsafeMap = new UnsafeMap();
        SafeMap safeMap = new SafeMap();

        Runnable unsafeTask = () -> {
            for (int i = 0; i < 100; i++) {
                unsafeMap.put(Thread.currentThread().getName() + "-" + i, i);
            }
        };

        Runnable safeTask = () -> {
            for (int i = 0; i < 100; i++) {
                safeMap.put(Thread.currentThread().getName() + "-" + i, i);
            }
        };

        Thread[] unsafeThreads = new Thread[10];
        Thread[] safeThreads   = new Thread[10];

        for (int i = 0; i < 10; i++) {
            unsafeThreads[i] = new Thread(unsafeTask, "Unsafe-" + i);
            safeThreads[i]   = new Thread(safeTask,   "Safe-" + i);
        }

        for (int i = 0; i < 10; i++) {
            unsafeThreads[i].start();
            safeThreads[i].start();
        }

        for (int i = 0; i < 10; i++) {
            unsafeThreads[i].join();
            safeThreads[i].join();
        }

        System.out.println("=== Natijalar ===");
        System.out.println("Kutilgan          : 1000");
        System.out.println("Unsafe (race)     : " + unsafeMap.size());
        System.out.println("Safe (thread-safe): " + safeMap.size()); // = 1000 ✅
    }
}

class UnsafeMap {
    private final Map<String, Integer> map = new HashMap<>();

    public void put(String key, int value) {
        map.put(key, value);
    }

    public int size() {
        return map.size();
    }
}

class SafeMap {
    private final Map<String, Integer> map = new ConcurrentHashMap<>();

    public void put(String key, int value) {
        map.put(key, value);
    }

    public int size() {
        return map.size();
    }
}