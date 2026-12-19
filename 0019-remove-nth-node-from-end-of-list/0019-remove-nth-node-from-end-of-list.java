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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        // 1. Dummy node simplifies edge cases like removing the head node
        ListNode dummy = new ListNode(0, head);
        ListNode slow = dummy;
        ListNode fast = dummy;

        // 2. Move fast n steps ahead to create a fixed gap of n nodes
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        // 3. Move both pointers together until fast reaches the last node
        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }

        // 4. Skip the nth node from the end and return the updated head
        slow.next = slow.next.next;
        return dummy.next;
    }
}