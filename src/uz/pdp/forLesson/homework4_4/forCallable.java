package uz.pdp.forLesson.homework4_4;

import java.util.concurrent.*;

    public class forCallable {
        static void main() throws ExecutionException, InterruptedException {
            ExecutorService executorService = Executors.newFixedThreadPool(10);
            long begin = System.currentTimeMillis();

            Callable<Boolean> checkUzcard = () -> {
                TimeUnit.SECONDS.sleep(2);
                System.out.println("Checking sender...");
                return true;
            };

            Future<Boolean> uzCardCheckRespond = executorService.submit(checkUzcard);
            while (!uzCardCheckRespond.isDone()) {
                System.out.println("Task is not finished...");
                Thread.sleep(400);
            }
            System.out.println("Result: " + uzCardCheckRespond.get());

            long end = System.currentTimeMillis();
            System.out.println(end - begin);
            executorService.shutdown();
        }
    }
