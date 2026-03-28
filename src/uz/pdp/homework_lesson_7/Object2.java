package uz.pdp.homework_lesson_7;

public class Object2 {

    public static void main(String[] args) {

        Location location = new Location("USA", "NEW-YORK", 243);
        System.out.println(location);

        User user = new User();
        System.out.println(user.getName());
        System.out.println(user.getPhone());
        System.out.println(user.getLocation());

        User user2 = new User(
                "Elmurod",
                998901234,
                new Location("Samarkand", "Urgut", 15)
        );

        System.out.println(user2.getName());
        System.out.println(user2.getPhone());
        System.out.println(user2.getLocation());
    }
}