package uz.pdp.forLesson.homework4_4;

import java.util.List;
import java.util.concurrent.*;

public class forth {

    static void executeCallableTasks(ExecutorService executor)
            throws ExecutionException, InterruptedException {

        Callable<Boolean> checkUzcard;
        checkUzcard = () -> {
            TimeUnit.SECONDS.sleep(2);
            System.out.println("Checking sender...");
            return true;
        };

        Future<Boolean> future = executor.submit(checkUzcard);

        while (!future.isDone()) {
            System.out.println("Task is not finished...");
            Thread.sleep(400);
        }
        System.out.println("Result: " + future.get());
    }

    static void executeCallableTasks(ExecutorService executor, Callable<Boolean> callable)
            throws ExecutionException, InterruptedException {

        Future<Boolean> future = executor.submit(callable);

        while (!future.isDone()) {
            System.out.println("Task is not finished...");
            Thread.sleep(400);
        }
        System.out.println("Result: " + future.get());
    }

    static void executeCallableTasks(ExecutorService executor, List<Callable<Boolean>> callables)
            throws ExecutionException, InterruptedException {

        for (Callable<Boolean> callable : callables) {
            Future<Boolean> future = executor.submit(callable);

            while (!future.isDone()) {
                System.out.println("Task is not finished...");
                Thread.sleep(400);
            }
            System.out.println("Result: " + future.get());
        }
    }

    static void main() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(10);

        executeCallableTasks(executor);

        executeCallableTasks(executor, () -> {
            TimeUnit.SECONDS.sleep(1);
            return true;
        });

        executeCallableTasks(executor, List.of(
                () -> { TimeUnit.SECONDS.sleep(1); return true; },
                () -> { TimeUnit.SECONDS.sleep(2); return false; }
        ));

        executor.shutdown();
    }
}
