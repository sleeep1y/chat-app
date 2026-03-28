package uz.pdp.forLesson.homework4_5;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingletonExample {
    static void main() {

        ExecutorService executorService = Executors.newFixedThreadPool(4);
        for (int i = 0; i < 500; i++)
            executorService.execute(() -> System.out.println(System.identityHashCode(Singleton.getInstance())));
    }
}