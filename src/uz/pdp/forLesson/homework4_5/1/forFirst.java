package uz.pdp.forLesson.homework4_5;

public class forFirst {

    private int arr[];
    private int start;
    private int end;
    private int searchNumber;

    public forFirst(int[] arr, int start, int end, int searchNumber) {
        this.arr = arr;
        this.start = start;
        this.end = end;
        this.searchNumber = searchNumber;
    }

    protected Integer compute() {
        return processSearch();
    }

    private Integer processSearch() {
        int count = 0;

        for (int i = start; i < end; i++) {
            if (arr[i] == searchNumber) {
                count++;
            }
        }
        return count;
    }
}
