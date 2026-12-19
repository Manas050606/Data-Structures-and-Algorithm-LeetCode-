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
    public ListNode partition(ListNode head, int x) {
        // 1. Two dummy nodes to build the two partitions
        ListNode beforeHead = new ListNode(0);
        ListNode afterHead = new ListNode(0);
        
        ListNode before = beforeHead;
        ListNode after = afterHead;

        // 2. Partition nodes while preserving relative order
        while (head != null) {
            if (head.val < x) {
                before.next = head;
                before = before.next;
            } else {
                after.next = head;
                after = after.next;
            }
            head = head.next;
        }

        // 3. Terminate the second list to avoid cycles and connect both lists
        after.next = null;
        before.next = afterHead.next;

        return beforeHead.next;
    }
}