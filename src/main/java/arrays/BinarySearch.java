package arrays;

public class BinarySearch {

    static void main() {
        var b = new BinarySearch();
        System.out.println(
                b.search(
                        new int[]{-1, 0, 3, 5, 9, 12},
                        9
                )
        );
    }

    // Time complexity O(LogN) and space complexity O(1)
    public int search(int[] nums, int target) {
        return search(0, nums.length, nums, target);
    }

    public int search(int start, int end, int[] nums, int target) {
        if (start >= end)
            return -1;

        int mid = start + (end - start) / 2;
        if (nums[mid] == target)
            return mid;

        if (target > nums[mid]) {
            return search(mid + 1, end, nums, target);
        } else {
            return search(start, mid, nums, target);
        }
    }
}
