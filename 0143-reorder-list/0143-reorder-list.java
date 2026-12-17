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
        ListNode fast = head;
        ListNode slow = head;

        while (fast.next != null && fast.next.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        ListNode curr = slow.next;
        while (curr != null && curr.next != null) {
            ListNode temp = curr.next;
            curr.next = temp.next;
            temp.next = slow.next;
            slow.next = temp;
        }
        ListNode first = head;
        ListNode second = slow.next;
        slow.next = null;
        while (second != null) {
            ListNode temp = second.next;
            second.next = first.next;
            first.next = second;
            first = second.next;
            second = temp;
        }
    }
}