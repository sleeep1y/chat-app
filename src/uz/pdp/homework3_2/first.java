package uz.pdp.homework3_2;

public class first {
    public static <T extends Comparable<T>> int compare(T obj1, T obj2) {
        return obj1.compareTo(obj2);
    }
}

class GenericMethodTest {
    static void main() {
        int compare = first.compare(12, 13);
        System.out.println(compare);
    }
}
