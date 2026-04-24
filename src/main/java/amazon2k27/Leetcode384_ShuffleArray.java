package amazon2k27;

import java.util.Random;


// Space O(n)
// Time O(n)

class Solution {
    private int[] nums;
    private int[] original;

    private final Random random;

    public Solution(int[] nums) {
        this.nums = nums;
        this.original = nums.clone();
        this.random = new Random();
    }

    public int getRand(int start, int end) {
        return random.nextInt(end - start) + start;
    }

    public int[] reset() {
        this.nums = this.original;
        this.original = this.original.clone();
        return original;
    }

    public int[] shuffle() {
        for(int i = 0; i < nums.length; i++) {
            swapAt(i, getRand(i, nums.length));
        }
        return nums;
    }

    private void swapAt(int i, int rand) {
        int tmp = nums[i];
        nums[i] = nums[rand];
        nums[rand] = tmp;
    }
}
public class Leetcode384_ShuffleArray {
}
