import uz.pdp.forLesson.homework4_5.Singleton;

void main() {

    ExecutorService executorService = Executors.newFixedThreadPool(4);
    for (int i = 0; i < 500; i++)
        executorService.execute(() -> IO.println(System.identityHashCode(Singleton.getInstance())));
}