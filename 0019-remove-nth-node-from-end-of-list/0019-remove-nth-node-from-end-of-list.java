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
        // ListNode a = head;
        // ListNode b = head;
        // for (int i = 0; i<n; i++) {
        //     if (a == null) return null;
        //     a = a.next;
        // }
        // if (a == null) return head.next;
        // ListNode temp = head;

        // while (a != null) {
        //     a = a.next;
        //     temp = b;
        //     b = b.next;
        // }
        // temp.next = b.next;
        
        // return head;

        ListNode a = head;
        ListNode b = head;
        for (int i = 0; i<n; i++) {
            if (a == null) return null;
            a = a.next;
        }
        if (a == null) return head.next;
        // ListNode temp = head;

        while (a.next != null) {
            a = a.next;
            b = b.next;
        }
        if (b.next != null) {
            b.next = b.next.next;
        }
        return head;
    }
}