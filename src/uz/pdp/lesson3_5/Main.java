package uz.pdp.lesson3_5;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class Main {

    public static void main(String[] args) {

        Comparator<User> comparator =
                Comparator.comparing(User::getName)
                        .thenComparing(User::getPhone);

        Set<User> users = new TreeSet<>(comparator);

        users.add(new User("Ali", "998901234567"));
        users.add(new User("Vali", "998909876543"));
        users.add(new User("Ali", "998900000000"));
        users.add(new User("Sardor", "998931111111"));

        for (User user : users) {
            System.out.println(user);
        }
    }
}