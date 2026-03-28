package uz.pdp.homework3_4;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.UUID;

public class second {
    static void main() {
        LinkedList<Integer> integers1 = new LinkedList<>();
        integers1.add(23);
        integers1.add(123);
        integers1.add(1234);
        integers1.add(12345);
        LinkedList<Integer> integers2 = new LinkedList<>(integers1);
        integers2.add(23);
        /*System.out.println(integers2);
        integers2.set(1, 3);
        System.out.println(integers2);
        integers2.remove(0);
        System.out.println(integers2);
        integers2.remove(new Integer(3));
        System.out.println(integers2);
        integers2.removeAll(integers1);
        System.out.println(integers2);*/

//        integers2.forEach(item -> System.out.println(item));
//        integers2.forEach(System.out::println);
        System.out.println(integers2);
        integers2.sort(Comparator.naturalOrder());
        System.out.println(integers2);
        integers2.sort(Comparator.reverseOrder());
        System.out.println(integers2);

        LinkedList<User> users = new LinkedList<>();
        users.add(new User(12, "John"));
        users.add(new User(11, "John1"));
        users.add(new User(10, "John2"));
        users.add(new User(9, "John3"));

        users.sort(Comparator.naturalOrder());
        System.out.println(users);
    }
}

class User implements Comparable<User> {
    private final String id;
    private final int age;
    private final String name;

    public User(int age, String name) {
        this.id = UUID.randomUUID().toString();
        this.age = age;
        this.name = name;
    }

    @Override
    public int compareTo(User other) {
        return Integer.compare(this.age, other.age);
    }

    @Override
    public String toString() {
        return "User{"+
                ", age=" + age +
                ", name='" + name + '\'' +
                '}';
    }
}
