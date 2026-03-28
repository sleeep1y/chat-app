package uz.pdp.homework3_7;

import java.util.*;

public class HomeTask {
    public static void main(String[] args) {
        Map<Integer, List<User>> homeRegistry = new HashMap<>();

        List<User> usersInHome10 = new ArrayList<>();
        usersInHome10.add(new User("Ali", "+998901234567", Role.FATHER));
        usersInHome10.add(new User("Vali", "+998907654321", Role.CHILD));

        List<User> usersInHome25 = new ArrayList<>();
        usersInHome25.add(new User("Salima aya", "+998911112233", Role.GRANDMA));

        homeRegistry.put(10, usersInHome10);
        homeRegistry.put(25, usersInHome25);

        displayHomes(homeRegistry);
    }

    public static void displayHomes(Map<Integer, List<User>> map) {
        System.out.println("======= UY VA UNDA YASHOVCHILAR RO'YXATI =======");

        for (Map.Entry<Integer, List<User>> entry : map.entrySet()) {
            System.out.println("\nUy raqami: " + entry.getKey());
            System.out.println("Yashovchilar:");

            for (User user : entry.getValue()) {
                System.out.println(" - " + user);
            }
            System.out.println("----------------------------------------------");
        }
    }
}
