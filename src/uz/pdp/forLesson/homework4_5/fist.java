package uz.pdp.forLesson.homework4_5;

import java.util.concurrent.ForkJoinPool;

public class fist {
    static void main() {

        int[] arr = new int[]{1, 2, 3, 4, 1, 6, 321, 12, 124, 5, 3, 5, 6};
        int start = 0;
        int end = arr.length - 1;
        int searchNumber = 3;

        ForkJoinPool pool = ForkJoinPool.commonPool();

        SearchTask task = new SearchTask(arr, start, end, searchNumber);

        int result = pool.invoke(task);

        System.out.println(searchNumber + " found " + result + " times ");
    }
}
