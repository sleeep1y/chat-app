package uz.pdp.forLesson.homework4_3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class forth {

    static void main() throws InterruptedException {

        ThreadSafeList list = new ThreadSafeList();

        Thread[] addThreads = new Thread[5];
        for (int i = 0; i < 5; i++) {
            final int index = i;
            addThreads[i] = new Thread(() -> {
                for (int j = 0; j < 5; j++) {
                    list.add("Thread-" + index + "-Item-" + j);
                }
            }, "Add-" + i);
        }

        Thread[] readThreads = new Thread[2];
        for (int i = 0; i < 2; i++) {
            readThreads[i] = new Thread(() -> {
                list.readAll();
            }, "Read-" + i);
        }

        Thread[] updateThreads = new Thread[2];
        for (int i = 0; i < 2; i++) {
            final int index = i;
            updateThreads[i] = new Thread(() -> {
                list.update(index, "Updated-" + index);
            }, "Update-" + i);
        }

        Thread[] deleteThreads = new Thread[2];
        for (int i = 0; i < 2; i++) {
            final int index = i;
            deleteThreads[i] = new Thread(() -> {
                list.delete(index);
            }, "Delete-" + i);
        }

        System.out.println("=== CREATE ===");
        for (Thread t : addThreads) t.start();
        for (Thread t : addThreads) t.join();
        System.out.println("Jami elementlar: " + list.size());

        System.out.println("\n=== READ ===");
        for (Thread t : readThreads) t.start();
        for (Thread t : readThreads) t.join();

        System.out.println("\n=== UPDATE ===");
        for (Thread t : updateThreads) t.start();
        for (Thread t : updateThreads) t.join();
        System.out.println("Update dan keyin: " + list.get(0) + ", " + list.get(1));

        System.out.println("\n=== DELETE ===");
        System.out.println("Delete dan oldin: " + list.size());
        for (Thread t : deleteThreads) t.start();
        for (Thread t : deleteThreads) t.join();
        System.out.println("Delete dan keyin: " + list.size());
    }
}

class ThreadSafeList {

    private final List<String> list = Collections.synchronizedList(new ArrayList<>());

    public void add(String value) {
        list.add(value);
        System.out.println("[" + Thread.currentThread().getName() + "] qo'shdi: " + value);
    }

    public void readAll() {
        synchronized (list) {
            for (String item : list) {
                System.out.println("[" + Thread.currentThread().getName() + "] o'qidi: " + item);
            }
        }
    }

    public String get(int index) {
        return list.get(index);
    }

    // UPDATE
    public void update(int index, String newValue) {
        synchronized (list) {
            if (index < list.size()) {
                list.set(index, newValue);
                System.out.println("[" + Thread.currentThread().getName() + "] yangiladi: index=" + index + " → " + newValue);
            }
        }
    }

    public void delete(int index) {
        synchronized (list) {
            if (index < list.size()) {
                String removed = list.remove(index);
                System.out.println("[" + Thread.currentThread().getName() + "] o'chirdi: " + removed);
            }
        }
    }

    public int size() {
        return list.size();
    }
}