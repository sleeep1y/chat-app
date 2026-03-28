package uz.pdp.homework3_4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class first {
    static void main(String[] args) {
        var arrayList = new ArrayList<>();
        var linkedList = new LinkedList<>();

        arrayList.add("Yahyo1");
        arrayList.add("Yahyo2");
        arrayList.add("Yahyo3");
        arrayList.add("Yahyo4");
        arrayList.add("Yahyo5");
        arrayList.add("Yahyo6");
        arrayList.add("Yahyo7");
        arrayList.add("Yahyo8");
        arrayList.add("Yahyo9");
        arrayList.add("Yahyo10");

        linkedList.add("Bilol1");
        linkedList.add("Bilol2");
        linkedList.add("Bilol3");
        linkedList.add("Bilol4");
        linkedList.add("Bilol5");

        linkedList.addAll(arrayList);
        linkedList.addFirst("o'z ism");
        linkedList.addLast("o'z ism");


        Iterator<Object> it = linkedList.iterator();
        System.out.println("Islar jadvali: ");

        while (it.hasNext()) {
            String ism = it.next().toString();
            System.out.println(ism);
        }
    }
}
