package uz.pdp.homework3_2;

import java.util.Arrays;
import java.util.Objects;

public class GenericClass<ArrayList> {

    private Object[] elementData;

    private int size;


    public GenericClass() {
        this.elementData = new Object[10];
    }

    public GenericClass(int initialCapacity) {
        if (initialCapacity < 0) throw new IllegalArgumentException("Hajm manfiy bo'lishi mumkin emas!");
        this.elementData = new Object[initialCapacity];
    }

    public void add(String element) {
        ensureCapacity();
        elementData[size++] = element;
        System.out.println(element + " is Added");
    }

    public void remove(int index) {
        Objects.checkIndex(index, elementData.length);
        int movedNumber = size - index - 1;
        if (movedNumber > 0) {
            System.arraycopy(elementData, index + 1, elementData, index, movedNumber);
        }
        elementData[--size] = null;
        System.out.println("This" + index + "is deleted");
    }

    @SuppressWarnings("Unchecked")
    public ArrayList get(int index) {
        Objects.checkIndex(index, elementData.length);
        return (ArrayList) elementData[index];
    }

    public int size() {
        return size;
    }

    public void clear() {
        for (int i = 0; i < size; i++) {
            elementData[i] = null;
        }
        size = 0;
        System.out.println("List is clear");
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void ensureCapacity() {
        if (size == elementData.length) {
            int newCapacity = elementData.length * 2 + 1;
            elementData = Arrays.copyOf(elementData, newCapacity);
        }
    }
    @Override
    public String toString() {
        return Arrays.toString(Arrays.copyOf(elementData, size));
    }
}



