package uz.pdp.forLesson;

import java.util.*;

public class DictionaryApp {
    public static void main(String[] args) {
        Map<String, List<String>> dictionary = new HashMap<>();

        dictionary.put("olma", Arrays.asList("apple", "fruit"));
        dictionary.put("kitob", Arrays.asList("book", "volume", "manual"));
        dictionary.put("yaxshi", Arrays.asList("good", "well", "fine"));

        System.out.println("--- Lug'at tarkibi ---");
        dictionary.forEach((uz, enList) -> {
            System.out.println(uz + " -> " + String.join(", ", enList));
        });

        Scanner scanner = new Scanner(System.in);
        System.out.print("\nSo'z kiriting (O'zbekcha yoki Inglizcha): ");
        String searchWord = scanner.nextLine().toLowerCase();

        searchInDictionary(dictionary, searchWord);
    }

    public static void searchInDictionary(Map<String, List<String>> dict, String word) {
        boolean found = false;

        if (dict.containsKey(word)) {
            System.out.println("O'zbekcha so'z topildi: " + word);
            System.out.println("Tarjimalari: " + dict.get(word));
            found = true;
        }

        for (Map.Entry<String, List<String>> entry : dict.entrySet()) {
            if (entry.getValue().contains(word)) {
                System.out.println("Inglizcha so'z topildi: " + word);
                System.out.println("O'zbekcha ma'nosi: " + entry.getKey());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Kechirasiz, lug'atda bunday so'z mavjud emas.");
        }
    }
}