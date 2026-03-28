package uz.pdp.homework_9_1;

public class Application {
    public static  Application instance;


    private Application() {
    }

    public static Application getInstance() {
        if (instance == null) {
            instance = new Application();
        }
        return instance;
    }

    public void run() {
        System.out.println("Application is launching\n");

        Phone phone1 = new Phone("iPhone 15 Pro", Model.Iphone, 256);
        Phone phone2 = new Phone("Galaxy S24", Model.SamSung, 512);
        Phone phone3 = new Phone("Redmi Note 13", Model.Redmi, 128);
        Phone phone4 = new Phone("iPhone 14", Model.Iphone, 128);

        System.out.println("=== Phones ===");
        System.out.println(phone1);
        System.out.println(phone2);
        System.out.println(phone3);
        System.out.println(phone4);

        System.out.println("\n=== Extra Information ===");
        System.out.println("Jami telefonlar: 4 ta");
        System.out.println("Eng katta storage: " + phone2.getStorage() + "GB");
    }
}
