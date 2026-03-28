package uz.pdp.homework3_3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class Book {
    static void main() {
        List<String> list1 = new ArrayList<>();
        list1.add("Pride and Prejudice 1");
        list1.add("Pride and Prejudice 2");
        list1.add("Pride and Prejudice 3");
        list1.add("Pride and Prejudice 4");
        list1.add("Pride and Prejudice 5");
        list1.add("Pride and Prejudice 6");
        list1.add("Pride and Prejudice 7");
        list1.add("Pride and Prejudice 8");
        list1.add("Pride and Prejudice 9");
        list1.add("Pride and Prejudice 10");

        List<String> list2 = new ArrayList<>();
        Random rand = new Random();

        for (int i = 0; i < 5; i++) {
            int randomIndex = rand.nextInt(list1.size());

            String randomBook = list1.get(randomIndex);

            list2.add(randomBook);
        }

        System.out.println("--- O'chirishdan oldingi holat ---");
        System.out.println("List 1:");
        printList(list1);
        System.out.println("\nList 2 (Random tanlanganlar):");
        printList(list2);


        Iterator<String> iterator = list1.iterator();
        while (iterator.hasNext()) {
            String currentBook = iterator.next();
            if (list2.contains(currentBook)) {
                iterator.remove();
            }
        }

        System.out.println("\n--- O'chirishdan keyingi holat (list1 dan list2 ayirildi) ---");
        System.out.println("Yangilangan List 1:");
        printList(list1);
        System.out.println("\nList 2 (o'zgarishsiz qoladi):");
        printList(list2);
    }


    private static void printList(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            System.out.println("- " + it.next());
        }
    }
}
