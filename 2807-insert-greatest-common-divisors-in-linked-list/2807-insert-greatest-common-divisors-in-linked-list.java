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
    public ListNode insertGreatestCommonDivisors(ListNode head) {
                ListNode curr = head;

        // 1. Iterate through every pair of adjacent nodes
        while (curr != null && curr.next != null) {
            // 2. Calculate GCD and create the new node pointing to curr.next
            int gcdVal = gcd(curr.val, curr.next.val);
            ListNode gcdNode = new ListNode(gcdVal, curr.next);

            // 3. Insert gcdNode between curr and the original next node
            curr.next = gcdNode;

            // 4. Advance curr to the next original node
            curr = gcdNode.next;
        }

        return head;
    }

    // Euclidean algorithm to find GCD
    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}