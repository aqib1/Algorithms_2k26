package jafferies;

import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

public class QuickSort {

    // Time complexity Best, Avg = O(nLogn) and worst case O(n2) when array is fully sorted in asc or desc
    // Space complexity Best, Avg = O(Logn) and worst case O(n)
    static void main() {
        var sort = new QuickSort();
        IO.println(
                sort.quickSort(List.of(3, 1, 4, 2, 5, 7, 3))
        );
    }

    public List<Integer> quickSort(List<Integer> arr) {
        int [] data = arr.stream().mapToInt(x -> x).toArray();
        sort(data);
        return IntStream.of(data).boxed().toList();
    }

    private void sort(int[] arr) {
        if(Objects.isNull(arr) || arr.length == 0)
            return;

        sort(arr, 0 , arr.length - 1);
    }

    private void sort(int[] arr, int low, int high) {
        if(low < high) {
            var pivot = lomutoPartition(arr, low, high);

            sort(arr, low, pivot - 1);
            sort(arr, pivot + 1, high);
        }
    }

    private int lomutoPartition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for(int j = low; j < high; j++) {
            if(arr[j] < pivot) {
                i++;
                swap(arr, i , j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }

}
