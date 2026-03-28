package uz.pdp.forLesson.homework4_5;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Second {
    static void main() throws ExecutionException, InterruptedException {
        register();
        System.out.println(returnSuggestMassage());

        for (int i = 0; i < 10; i++) {
            System.out.println("Massage" + i);
            Thread.sleep(20);
        }

    }

    private static String returnSuggestMassage() throws InterruptedException {

        Thread.sleep(500);
        return "Return Successfully registered, please check you inbox!!!";
    }

    private static void register() {

        ExecutorService executor = Executors.newFixedThreadPool(10);

        CompletableFuture.runAsync(() -> {
            System.out.println("UserDate sent to DataBase: " + Thread.currentThread());
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("UserDate save to DataBase: " + Thread.currentThread());
        }, executor);

        CompletableFuture.runAsync(() -> {
            System.out.println("Email Sending: " + Thread.currentThread());
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Email Sent: " + Thread.currentThread());
        }, executor);
        executor.shutdown();
    }
}
