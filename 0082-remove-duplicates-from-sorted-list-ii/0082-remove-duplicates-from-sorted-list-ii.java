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
    public ListNode deleteDuplicates(ListNode head) {
        // 1. Dummy node handles cases where the original head has duplicates
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;
        ListNode curr = head;

        while (curr != null) {
            // 2. Check if curr starts a sequence of duplicate values
            if (curr.next != null && curr.val == curr.next.val) {
                // Move curr to the last node in this duplicate sequence
                while (curr.next != null && curr.val == curr.next.val) {
                    curr = curr.next;
                }
                // 3. Bypass all nodes with this duplicate value
                prev.next = curr.next;
            } else {
                // 4. Node is distinct, so safely advance prev
                prev = prev.next;
            }
            // Move curr forward to inspect the next node
            curr = curr.next;
        }

        return dummy.next;
    }
}