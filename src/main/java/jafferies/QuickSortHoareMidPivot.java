package jafferies;


import java.util.Arrays;
import java.util.Objects;

public class QuickSortHoareMidPivot {

    // Time complexity Best, Avg = O(nLogn) and worst case O(n2) when array is fully sorted in asc or desc
    // Space complexity Best, Avg = O(Logn) and worst case O(n)
    static void main() {
        var sort = new QuickSortHoareMidPivot();
        var data = new int[] {3, 1, 4, 2, 5, 7, 3};
        sort.sort(data);
        IO.println(Arrays.toString(data));
    }

    public void sort(int [] arr) {
        if(Objects.isNull(arr) || arr.length == 0)
            return;

        sort(arr, 0, arr.length - 1);
    }

    public void sort(int[] arr, int low, int high)  {
        if(low < high) {
            int pivot = hoarePartitionWithMid(arr, low, high);

            sort(arr, low, pivot);
            sort(arr, pivot + 1, high);
        }
    }

    private int hoarePartitionWithMid(int[] arr, int low, int high) {
        int mid = low + (high - low) / 2;
        swap(arr, low, mid);
        int pivot = arr[low];

        int i = low - 1;
        int j = high + 1;

        while(true) {
            do {
                i++;
            }while(arr[i] < pivot);

            do {
                j--;
            }while(arr[j] > pivot);

            if(i >= j)
                return j;

            swap(arr, i, j);
        }
    }

    private void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }
}
