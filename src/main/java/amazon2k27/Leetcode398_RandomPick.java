package amazon2k27;

import java.util.*;

/**
 * Example 1:
 *
 * Input
 * ["Solution", "pick", "pick", "pick"]
 * [[[1, 2, 3, 3, 3]], [3], [1], [3]]
 * Output
 * [null, 4, 0, 2]
 *
 * Explanation
 * Solution solution = new Solution([1, 2, 3, 3, 3]);
 * solution.pick(3); // It should return either index 2, 3, or 4 randomly. Each index should have equal probability of returning.
 * solution.pick(1); // It should return 0. Since in the array only nums[0] is equal to 1.
 * solution.pick(3); // It should return either index 2, 3, or 4 randomly. Each index should have equal probability of returning.
 *
 * */
// Time O(n) and Space O(n)
class Solution1 {
    private final Map<Integer, List<Integer>> valueIndexes;
    private final Random rand;
    public Solution1(int[] nums) {
        this.rand = new Random();
        this.valueIndexes = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
           if(!valueIndexes.containsKey(nums[i])) {
               valueIndexes.put(nums[i], new ArrayList<>(List.of(i)));
           } else {
               valueIndexes.get(nums[i]).add(i);
           }
        }
    }

    public int pick(int target) {
        int l = valueIndexes.get(target).size();
        return valueIndexes.get(target).get(rand.nextInt(l));
    }
}

public class Leetcode398_RandomPick {
}
