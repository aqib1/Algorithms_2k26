package jafferies;

import java.util.Arrays;
import java.util.Objects;

public class QuickSortMidPivot {

    // Time complexity
    //      Best    = O(nlogn)
    //      Avg     = O(nlogn)
    //      Worst   = O(n2)

    // Space complexity
    //      Best    = O(logn)
    //      Avg     = O(logn)
    //      Worst   = O(n)
    static void main() {
        var sort = new QuickSortMidPivot();
        var data = new int[]{3, 1, 4, 2, 5, 7, 3};
        sort.sort(data);
        IO.println(Arrays.toString(data));
    }

    private void sort(int[] arr) {
        if (Objects.isNull(arr) || arr.length == 0)
            return;

        sort(arr, 0, arr.length - 1);
    }

    public void sort(int[] arr, int low, int high) {
        if (low < high) {
            int pivot = partition(arr, low, high);

            sort(arr, low, pivot - 1);
            sort(arr, pivot + 1, high);
        }
    }

    private int partition(int[] arr, int low, int high) {
        int mid = low + (high - low) / 2;
        swap(arr, mid, high);
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j);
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
