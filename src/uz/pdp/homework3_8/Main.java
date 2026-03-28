package uz.pdp.homework3_8;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Car> cars = new ArrayList<>();
        cars.add(new Car("Chevrolet", "Oq", "Gentra"));
        cars.add(new Car("Hyundai", "Qora", "Elantra"));
        cars.add(new Car("BYD", "Kulrang", "Song Plus"));

        System.out.println("--- Iterator orqali: ---");
        Iterator<Car> iterator = cars.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        System.out.println("\n--- ListIterator (Oldinga): ---");
        ListIterator<Car> listIterator = cars.listIterator();
        while (listIterator.hasNext()) {
            System.out.println(listIterator.next());
        }

        System.out.println("\n--- ListIterator (Orqaga): ---");
        while (listIterator.hasPrevious()) {
            System.out.println(listIterator.previous());
        }
    }
}
