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
    public ListNode deleteMiddle(ListNode head) {
        // 1. Edge case: only 1 node in the list
        if (head == null || head.next == null) {
            return null;
        }

        // 2. Give fast a 2-step head start so slow lands right before the middle node
        ListNode slow = head;
        ListNode fast = head.next.next;

        // 3. Move slow by 1 step and fast by 2 steps
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // 4. Skip the middle node
        slow.next = slow.next.next;

        return head;
    }
}