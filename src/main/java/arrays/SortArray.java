package arrays;

import java.util.Objects;

public class SortArray {
    private int[] nums;
    private int[] tmpArray;

    public int[] sortArray(int[] nums) {
        if (Objects.isNull(nums) || nums.length == 0)
            return nums;

        this.nums = nums;
        this.tmpArray = new int[nums.length];
        mergeSort(0, nums.length - 1);
        return nums;
    }

    private void mergeSort(int start, int end) {
        if (start >= end)
            return;
        int mid = start + (end - start) / 2;

        mergeSort(start, mid);
        mergeSort(mid + 1, end);

        merge(start, mid, end);
    }

    private void merge(int start, int mid, int end) {
        for (int i = start; i <= end; i++)
            tmpArray[i] = nums[i];

        int k = start;
        int i = start;
        int j = mid + 1;

        while (i <= mid && j <= end) {
            if (tmpArray[i] <= tmpArray[j]) {
                nums[k++] = tmpArray[i++];
            } else {
                nums[k++] = tmpArray[j++];
            }
        }

        while (i <= mid) {
            nums[k++] = tmpArray[i++];
        }

        while (j <= end) {
            nums[k++] = tmpArray[j++];
        }
    }
}
