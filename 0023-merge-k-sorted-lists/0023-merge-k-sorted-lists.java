/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    static class Pair implements Comparable<Pair> {
        int x;
        ListNode y;
        Pair(int x, ListNode y) {
            this.x = x;
            this.y = y;
        }
        public int compareTo(Pair that) {
            return Integer.compare(this.x, that.x);
        }
    }

    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) return null;

        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for (ListNode root : lists) {
            if (root != null) pq.offer(new Pair(root.val, root));
        }

        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;

        while (!pq.isEmpty()) {
            Pair t = pq.poll();
            temp.next = t.y;
            temp = temp.next;
            if (t.y.next != null) pq.offer(new Pair(t.y.next.val, t.y.next));
        }
        return dummy.next;
    }
}