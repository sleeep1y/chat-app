package uz.pdp.homework4_2;


public class FieldVisibilityExample {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("=== BEZ VOLATILE (muammo) ===");
        UnsafeRunnable unsafe = new UnsafeRunnable();
        Thread u1 = new Thread(unsafe, "Unsafe-1");
        Thread u2 = new Thread(unsafe, "Unsafe-2");
        u1.start();
        u2.start();
        Thread.sleep(500);
        unsafe.stop();
        Thread.sleep(500);

        System.out.println("\n=== VOLATILE BILAN (yechim) ===");
        SafeRunnable safe = new SafeRunnable();
        Thread s1 = new Thread(safe, "Safe-1");
        Thread s2 = new Thread(safe, "Safe-2");
        s1.start();
        s2.start();
        Thread.sleep(500);
        safe.stop();
        Thread.sleep(500);

        System.out.println("\nDastur tugadi.");
    }
}

class UnsafeRunnable implements Runnable {

    private boolean active = false;
    @Override
    public void run() {
        active = true;
        System.out.println(Thread.currentThread().getName() + " boshlandi");

        while (active) {
        }

        System.out.println(Thread.currentThread().getName() + " tugadi");
    }

    public void stop() {
        active = false;
        System.out.println("UnsafeRunnable.stop() chaqirildi — lekin threadlar ko'rmasligi mumkin!");
    }
}

class SafeRunnable implements Runnable {

    private volatile boolean active = false;

    @Override
    public void run() {
        active = true;
        System.out.println(Thread.currentThread().getName() + " boshlandi");

        while (active) {
        }

        System.out.println(Thread.currentThread().getName() + " tugadi ✅");
    }

    public void stop() {
        active = false;
        System.out.println("SafeRunnable.stop() chaqirildi — threadlar darhol ko'radi!");
    }
}
