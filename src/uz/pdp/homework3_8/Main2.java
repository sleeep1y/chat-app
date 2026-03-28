package uz.pdp.homework3_8;

import java.util.*;

public class Main2 {
    public static void main(String[] args) {
        User originalUser = new User("Ali", "998901234567", Role.FATHER);

        List<User> shallowCopies = new ArrayList<>();
        List<User> deepCopies = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            shallowCopies.add(originalUser.shallowCopy());
            deepCopies.add(originalUser.deepCopy());
        }

        displayListBothWays("Shallow Copies", shallowCopies);
        displayListBothWays("Deep Copies", deepCopies);
    }

    public static void displayListBothWays(String title, List<User> list) {
        System.out.println("\n=== " + title + " ===");
        ListIterator<User> it = list.listIterator();

        System.out.println("Oldinga (Forward):");
        while (it.hasNext()) {
            System.out.println("Index [" + it.nextIndex() + "]: " + it.next());
        }

        System.out.println("Orqaga (Backward):");
        while (it.hasPrevious()) {
            System.out.println("Index [" + it.previousIndex() + "]: " + it.previous());
        }
    }
}