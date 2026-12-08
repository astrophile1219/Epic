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
    //     Set<Integer> values = new HashSet<>();
    //     ListNode temp = head;
    //     ListNode help = null;

    //     while (temp != null) {
    //         if (values.contains(temp.val)) {
    //             help.next = temp.next;
    //         }
    //         else {
    //             values.add(temp.val);
    //             help = temp;
    //         }
    //         temp = temp.next;
    //     }
    // return head;

    ListNode current = head;
    while (current != null && current.next != null) {
        if (current.val == current.next.val) current.next = current.next.next;
        else current = current.next;
    }
        return head;
    }
}