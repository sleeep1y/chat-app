package uz.pdp.forLesson.homework4_4;

import java.util.concurrent.*;

public class secondFixed {

    static void forRunnable(ExecutorService executor) {
        executor.execute(() -> System.out.println("Runnable Task"));
    }

    static void forCallable(ExecutorService executor) throws ExecutionException, InterruptedException {
        Future<Boolean> future = executor.submit(() -> {
            TimeUnit.SECONDS.sleep(2);
            return true;
        });
        System.out.println(future.get());
    }

    static void main() throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        forRunnable(executorService);
        forCallable(executorService);

        executorService.shutdown();
    }
}
