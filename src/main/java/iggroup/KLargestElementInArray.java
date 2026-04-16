package iggroup;

import java.util.PriorityQueue;

public class KLargestElementInArray {

    static void main() {
        IO.println(
                findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 3)
        );
    }

    // Time O(nLogK) where n is total numbers and K is value of K
    // Space O(K)
    public static int findKthLargest(int[] nums, int k) {
        var minHeap = new PriorityQueue<Integer>();
        for (int i : nums) {
            if (k-- > 0)
                minHeap.offer(i);
            else if (!minHeap.isEmpty() && i > minHeap.peek()) {
                minHeap.poll();
                minHeap.offer(i);
            }
        }
        return minHeap.isEmpty() ? Integer.MIN_VALUE : minHeap.poll();
    }
}
