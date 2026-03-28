package uz.pdp.forLesson.homework4_5;

import java.util.concurrent.ForkJoinPool;

public class First {
    static void main() {

        int size = 500_000_000;
        double[] arr = new double[size];

        for (int i = 0; i < size; i++) {
            arr[i] = Math.random();
        }

        ForkJoinPool forkJoinPool = new ForkJoinPool();
        CounterRecursiveTask counterRecursiveTask = new CounterRecursiveTask(arr, 0, size);
        long begin = System.currentTimeMillis();
        forkJoinPool.invoke(counterRecursiveTask);
        Integer join = counterRecursiveTask.join();
        long end = System.currentTimeMillis();
        System.out.println(join);
        System.out.println(end - begin);
    }
}
