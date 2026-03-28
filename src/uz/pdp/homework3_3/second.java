package uz.pdp.homework3_3;

import java.util.*;

public class second {
    static void main() {
        List<String> ismlar = new ArrayList<>();
        ismlar.add("Ali"); ismlar.add("Vali"); ismlar.add("Ali");
        ismlar.add("Gani"); ismlar.add("Hasan"); ismlar.add("Husan");
        ismlar.add("Ali");
        ismlar.add("Vali");
        ismlar.add("Olim"); ismlar.add("Sardor"); ismlar.add("Aziz");
        ismlar.add("Anvar"); ismlar.add("Sardor");
        ismlar.add("Jasur"); ismlar.add("Bobur"); ismlar.add("Ali");
        ismlar.add("Zafar"); ismlar.add("Lobar"); ismlar.add("Malika");
        ismlar.add("Olim");

        System.out.println("Dastlabi ro'yxat: " + ismlar);

        List<String> uniqueList = new ArrayList<>();
        Iterator<String> duplicateIterator = ismlar.iterator();

        while (duplicateIterator.hasNext()) {
            String ism = duplicateIterator.next();
            if (!uniqueList.contains(ism)) {
                uniqueList.add(ism);
            }
        }
        ismlar = uniqueList;

        System.out.println("\nDuplicatsiyadan keyingi ro'yxat: ");
        Iterator<String> displayIterator = ismlar.iterator();

        while (displayIterator.hasNext()) {
            System.out.println("Ism: " + displayIterator.next());
        }
    }
}
