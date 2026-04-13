package arrays;

import java.util.Arrays;

public class QuickSort {

    // Time complexity in best and avg case O(nlogn), but in worst case O(n2)
    // Space stack avg, best case O(logn) and worst O(n)
    static void main() {
        var data = new int[] {2, 3, 1, 2, 4, 5};
        var sort = new QuickSort();
        sort.sort(data);
        IO.println(Arrays.toString(data));
    }

    public void sort(int [] nums) {
        sort(nums, 0 , nums.length - 1);
    }

    public void sort(int [] nums, int start, int end) {
        if(start < end) {
            int pivot = lomutoPartition(nums, start, end);

            sort(nums, start, pivot - 1);
            sort(nums, pivot + 1, end);
        }
    }

    private int lomutoPartition(int[] nums, int low, int high) {
        int pivot = nums[high];
        int i = low - 1;
        for(int j = low; j <= high; j++) {
            if(nums[j] < pivot) {
                i++;
                swap(nums, i, j);
            }
        }
        swap(nums, i + 1, high);
        return i + 1;
    }

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }
}
