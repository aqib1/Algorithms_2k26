package amazon2k27;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;

// Space complexity O(n)
class MedianFinder {
    private final Queue<Integer> minHeap;
    private final Queue<Integer> maxHeap;

    public MedianFinder() {
        this.minHeap = new PriorityQueue<>();
        this.maxHeap = new PriorityQueue<>(Collections.reverseOrder());
    }

    // Time complexity OLog(n)
    public void addNum(int num) {
        this.maxHeap.offer(num);
        this.minHeap.offer(this.maxHeap.poll());
        if(minHeap.size() > maxHeap.size()) {
            maxHeap.offer(minHeap.poll());
        }
    }

    // Time complexity O(1)
    public double findMedian() {
        if(!minHeap.isEmpty() && minHeap.size() == maxHeap.size()) {
            return (minHeap.peek() + maxHeap.peek()) / 2.0;
        } else {
            if(minHeap.size() > maxHeap.size()) {
                return minHeap.peek();
            } else if(maxHeap.size() > minHeap.size()) {
                return maxHeap.peek();
            }
        }
        return -1;
    }
}

public class Leetcode295_FindMedianFromDataStream {
}
