package uz.pdp.homework3_6;

import java.util.Comparator;
import java.util.PriorityQueue;

public class second {
    static void main() {
        PriorityQueue<forTest> test = new PriorityQueue<>(
                Comparator.comparing(forTest::getName)
        );

        test.add(new forTest("John", "Iphone 15"));
        test.add(new forTest("Alice", "Samsung S23"));
        test.add(new forTest("Bob", "Pixel 8"));
        test.add(new forTest("Zohid", "Iphone 13"));

        System.out.println("Barcha elementlar: " + test);

        System.out.println("poll natijasi: " + test.poll());

        System.out.println("peek natijasi: " + test.peek());

        System.out.println("Oxirgi xolar: " + test);
    }
}
