package uz.pdp.homework3_7;

import java.util.*;

public class DictionaryApp {
    public static void main(String[] args) {
        Map<String, List<String>> dictionary = new HashMap<>();

        dictionary.put("olma", Arrays.asList("apple", "pomme"));
        dictionary.put("non", Arrays.asList("bread", "loaf"));
        dictionary.put("kitob", Arrays.asList("book", "manual", "volume"));

        System.out.println("--- Lug'at tarkibi ---");
        showDictionary(dictionary);

        Scanner scanner = new Scanner(System.in);
        System.out.print("\nSo'z kiriting (Uzb yoki Eng): ");
        String word = scanner.nextLine().toLowerCase();

        searchWord(dictionary, word);
    }

    public static void showDictionary(Map<String, List<String>> map) {
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    public static void searchWord(Map<String, List<String>> map, String search) {
        boolean found = false;

        if (map.containsKey(search)) {
            System.out.println("Topildi (Uzb->Eng): " + search + " - " + map.get(search));
            found = true;
        }

        if (!found) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                if (entry.getValue().contains(search)) {
                    System.out.println("Topildi (Eng->Uzb): " + search + " so'zining o'zbekchasi: " + entry.getKey());
                    found = true;
                    break;
                }
            }
        }

        if (!found) {
            System.out.println("Kechirasiz, lug'atda bunday so'z mavjud emas.");
        }
    }
}
