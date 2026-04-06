package iggroup;

import java.util.Comparator;
import java.util.PriorityQueue;

public class MergeKSortedList {

    // Let K is number of lists and N is total number of nodes
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode res = new ListNode();
        var minHeap = new PriorityQueue<ListNode>(
                lists.length,
                Comparator.comparingInt(l -> l.val)
        );


        for(var li: lists) // O(K) for K is number of lists
            if(li != null)
                minHeap.offer(li); // O(LogK) for insertion of K lists.
        // so total will be O(KLogK)

        // As N is the total number of nodes so
        var ptr = res;
        // O(N)
        while (!minHeap.isEmpty()) {
            var node = minHeap.poll(); // as heap is size limited by lists.lenght
            // and here we are not growing size of heap so it will be O(LogK)
            ptr.next = node;
            ptr = ptr.next;
            if(node.next != null)
                minHeap.offer(node.next);
        }

        // so overall it will be O(NLogK)
        // so now time will become O(KLogK) + O(NLogK)
        // as O(NLogK) > O(KLogK) because N > K so overall complexity will
        // be O(NLogK)

        // Space O(K)

        return res.next;
    }
}
