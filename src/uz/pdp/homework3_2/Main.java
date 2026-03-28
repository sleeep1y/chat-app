package uz.pdp.homework3_2;

public class Main {
    public static void main(String[] args) {
        GenericClass<String> list = new GenericClass<>(2);

        System.out.println("Ro'yxat bo'shmi? " + list.isEmpty());

        list.add("Java");
        list.add("Python");
        list.add("C++"); // Bu yerda massiv avtomatik kengayadi

        System.out.println("Hozirgi hajm: " + list.size());
        System.out.println("Elementlar: " + list);

        System.out.println("1-indeksdagi element: " + list.get(1));

        list.remove(0);
        System.out.println("O'chirilgandan keyin: " + list);

        list.clear();
        System.out.println("Tozalangandan keyin bo'shmi? " + list.isEmpty());
    }
}
