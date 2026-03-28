package uz.pdp.homework_9_1;

public class Main {
    static void main() {
        Application application = Application.getInstance();

        application.run();

        System.out.println("\n=== Singleton test ===");
        Application app2 = Application.getInstance();
        System.out.println("app == app2: " + (application == app2));
    }
}
