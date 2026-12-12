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
    public void reorderList(ListNode head) {
        if (head == null || head.next == null)
            return;

        ListNode fast = head;
        ListNode slow = head;

        while (fast.next != null && fast.next.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        ListNode curr = slow.next;

        while (curr != null && curr.next != null) {
            ListNode next = curr.next;

            curr.next = next.next;
            next.next = slow.next;
            slow.next = next;
        }

        ListNode first = head;
        ListNode second = slow.next;
        slow.next = null;

        while (second != null) {
            ListNode next = second.next;

            second.next = first.next;
            first.next = second;

            first = second.next;
            second = next;
        }
    }
}