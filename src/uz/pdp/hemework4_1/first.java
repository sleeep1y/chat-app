package uz.pdp.hemework4_1;

public class first {
    public static void main(String[] args) {

        Thread threadViaClass = new Thread() {
            @Override
            public void run() {
                System.out.println("Thread klassi orqali yaratilgan: " + getName());
            }
        };
        threadViaClass.setName("Mening-Maxsus-Threadim");
        threadViaClass.start();

        Runnable runnable = () -> {
            System.out.println("Runnable orqali yaratilgan: " + Thread.currentThread().getName());
        };

        Thread threadViaRunnable = new Thread(runnable, "Mening-Runnable-Threadim");
        threadViaRunnable.start();

        System.out.println("Asosiy thread nomi: " + Thread.currentThread().getName());
    }
}
