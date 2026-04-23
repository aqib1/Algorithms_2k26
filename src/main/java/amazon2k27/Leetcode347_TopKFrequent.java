package amazon2k27;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Leetcode347_TopKFrequent {
    /**
     * Given an integer array nums and an integer k, return the k most frequent elements. You may return the answer in any order.
     *
     *
     *
     * Example 1:
     *
     * Input: nums = [1,1,1,2,2,3], k = 2
     *
     * Output: [1,2]
     *
     * Example 2:
     *
     * Input: nums = [1], k = 1
     *
     * Output: [1]
     *
     * Example 3:
     *
     * Input: nums = [1,2,1,2,1,2,3,1,3,2], k = 2
     *
     * Output: [1,2]
     *
     * */

    static void main() {
        IO.println(Arrays.toString(topKFrequent(new int[] {1,1,1,2,2,3}, 2)));
    }

    // Time complexity O(nLogn)
    // Space complexity O(n)
    public static int[] topKFrequent(int[] nums, int k) {
        var maxHeap = new PriorityQueue<Map.Entry<Integer, Integer>>(
                (a, b) -> Integer.compare(b.getValue(), a.getValue())
        );

        var valuesCount = new HashMap<Integer, Integer>();
        for(int num: nums) {
            if(valuesCount.containsKey(num)) {
                valuesCount.put(num, valuesCount.get(num) + 1);
            } else {
                valuesCount.put(num, 1);
            }
        }

        for(var entry: valuesCount.entrySet())
            maxHeap.offer(entry);

        int[] response = new int[k];
        int i = 0;
        while (k-- > 0 && !maxHeap.isEmpty()) {
            response[i++] = maxHeap.poll().getKey();
        }
        return response;
    }
}
