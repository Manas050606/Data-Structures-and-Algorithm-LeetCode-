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
    public ListNode oddEvenList(ListNode head) {
        // Edge case: 0 or 1 node requires no reordering
        if (head == null || head.next == null) {
            return head;
        }

        ListNode odd = head;             // Starts at 1st node
        ListNode even = head.next;       // Starts at 2nd node
        ListNode evenHead = even;        // Saves the start of the even list

        // Rewire odd and even chains in a single pass
        while (even != null && even.next != null) {
            odd.next = even.next;        // Connect current odd to next odd
            odd = odd.next;              // Move odd pointer forward

            even.next = odd.next;        // Connect current even to next even
            even = even.next;            // Move even pointer forward
        }

        // Attach the even list to the end of the odd list
        odd.next = evenHead;

        return head;
    }
}