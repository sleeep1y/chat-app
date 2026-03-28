package uz.pdp.homework3_3;

import java.util.Arrays;
import java.util.Objects;
import java.util.Random;


public class first {

    private Integer[] elementData;
    private int size;

    public first() {
        this.elementData = new Integer[30];
        this.size = 0;
    }

    public void fillWithRandom(int count) {
        Random rand = new Random();
        for (int i = 0; i < count; i++) {

            if (size == elementData.length) grow();
            elementData[size++] = rand.nextInt(100);
        }
    }


    public Integer remove(int index) {
        Objects.checkIndex(index, size);
        Integer oldValue = elementData[index];
        int numToMove = size - index - 1;
        if (numToMove > 0) {
            System.arraycopy(elementData, index + 1, elementData, index, numToMove);
        }
        elementData[--size] = null;
        return oldValue;
    }

    private void grow() {
        int newCapacity = elementData.length * 2 + 1;
        elementData = Arrays.copyOf(elementData, newCapacity);
    }

    @Override
    public String toString() {
        return Arrays.toString(Arrays.copyOf(elementData, size));
    }


    public static void main(String[] args) {
        first list = new first();
        Random rand = new Random();


        list.fillWithRandom(30);
        System.out.println("Dastlabki list (size: " + list.size + "):");
        System.out.println(list);


        int randomIndex = rand.nextInt(list.size);
        System.out.println("\nTanlangan tasodifiy index: " + randomIndex);


        Integer removedValue = list.remove(randomIndex);
        System.out.println("O'chirilgan qiymat: " + removedValue);


        System.out.println("\nO'chirilgandan keyingi list (size: " + list.size + "):");
        System.out.println(list);
    }
}
