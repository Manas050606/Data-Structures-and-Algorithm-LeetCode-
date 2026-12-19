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
    public ListNode swapNodes(ListNode head, int k) {
        ListNode current = head;
        
        // 1. Move to the k-th node from the start
        for (int i = 1; i < k; i++) {
            current = current.next;
        }
        
        // Save the k-th node from the start
        ListNode firstNode = current;
        ListNode secondNode = head;
        
        // 2. Move both pointers until current reaches the last node
        while (current.next != null) {
            current = current.next;
            secondNode = secondNode.next;
        }
        
        // 3. Swap the values of the two nodes
        int temp = firstNode.val;
        firstNode.val = secondNode.val;
        secondNode.val = temp;
        
        return head;
    }
}