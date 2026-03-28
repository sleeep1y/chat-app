package uz.pdp.lesson3_5;

import java.util.HashSet;
import java.util.Set;

public class first {
    static void main() {
        Set<Character> alphabet = new HashSet<>();
        for (char c = 'A'; c <= 'Z'; c++) {
            alphabet.add(c);
            alphabet.forEach(System.out::println);
        }
    }
}
