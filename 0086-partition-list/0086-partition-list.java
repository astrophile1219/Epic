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
    public ListNode partition(ListNode head, int k) {
        if (head == null || head.next == null) return head;

        ListNode x = new ListNode();
        ListNode y = new ListNode();
        
        ListNode a = x;
        ListNode b = y;

        ListNode current = head;

        while (current != null) {
            if (current.val < k) {
                a.next = current;
                a = current;
            }
            else {
                b.next = current;
                b = current;
            }
            current = current.next;
        }

        b.next = null;
        a.next = y.next;
        return x.next;
    }
}