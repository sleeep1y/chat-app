package uz.pdp.homework3_6;

import java.util.Iterator;
import java.util.StringJoiner;

public class first<E>  implements Iterable<E>{
    private Object[] elements;

    private int size = 0;

    public first(int capacity) {
        this.elements = new Object[capacity];
    }

    public boolean equeue(E element) {
        if (size >= elements.length) return false;

        elements[size++] = element;
        return true;
    }


    @SuppressWarnings("unchecked")
    public E dequeue() {
        if (isEmpty())
            throw new RuntimeException("Queue is Empty");

        E frontElement = (E) elements[0];
        System.arraycopy(elements, 1, elements, 0, size - 1);
        elements[size - 1] = null;
        size--;
        return frontElement;
    }

    @Override
    public String toString() {
        var sj = new StringJoiner(", ", "[", "]");
        this.forEach(e -> sj.add(String.valueOf(e)));
        return sj.toString();
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            private int i = 0;
            @Override
            public boolean hasNext() {
                return i < size;
            }

            @Override
            @SuppressWarnings("unchecked")
            public E next() {
                return (E) elements[i++];
            }
        };
    }

    static void main() {
        var q = new first<Integer>(10);

        for (int i = 0; i < 10; i++) {
            q.equeue(i);
        }

        System.out.println("Boshlang'ich holat: " + q);

        q.dequeue();
        q.equeue(100);

        System.out.println("O'zgarishdan keyin: " + q);
    }
}
