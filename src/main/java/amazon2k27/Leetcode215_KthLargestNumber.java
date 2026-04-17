package amazon2k27;

import java.util.Objects;
import java.util.PriorityQueue;

public class Leetcode215_KthLargestNumber {

    static void main() {
        System.out.println(
                findKthLargest(new int[] {3,2,3,1,2,4,5,5,6}, 4)
        );
    }

    // Time complexity O(nLogK) where n is numbers from nums, and k are top k values.
    // Space complexity O(K)
    public static int findKthLargest(int[] nums, int k) {
        if (Objects.isNull(nums) || nums.length == 0)
            throw new IllegalArgumentException();
        var minHeap = new PriorityQueue<Integer>(k);
        for (int num : nums) {
            if (minHeap.isEmpty() || --k > 0) {
                minHeap.offer(num);
            } else if (num > minHeap.peek()) {
                minHeap.poll();
                minHeap.offer(num);
            }
        }
        return minHeap.isEmpty() ? -1 : minHeap.poll();
    }
}
