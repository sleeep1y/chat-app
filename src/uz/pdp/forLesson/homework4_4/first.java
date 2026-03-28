package uz.pdp.forLesson.homework4_4;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class first {

    static void main() throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        for (int i = 0; i < 200; i++) {

            int finalI = i;
            Runnable runnable = () -> {
                System.out.println(Thread.currentThread() + "::" + "Task executing (task number is:) " + finalI);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            };
            executorService.execute(runnable);
        }
        executorService.execute(() -> System.out.println("Main Task"));
        System.out.println(Thread.activeCount());
        System.out.println(executorService.awaitTermination(1, TimeUnit.SECONDS));
        executorService.execute(() -> System.out.println("Reject Task"));
    }
}
