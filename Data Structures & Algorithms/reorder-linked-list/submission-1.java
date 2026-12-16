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
        if (head == 0 || head.next == null) {
            return;
        }
        ListNode start = head;
        ListNode end = head;

        while (start != null && end.next != null) {
            start = start.next;
            end = end.next.next;
        }
        ListNode second = start.next;
        start.next = null;
        ListNode prev = null;

        while (second != null) {
            ListNode temp1 = second.next;
            second.next = prev;
            prev = second;
            second = temp;
        }

        ListNode first = head;
        second = prev;
        while (second != null) {
            ListNode temp1 = first.next;
            ListNode temp2 = second.next;

            first.next = second;
            second.next = temp2;

            first = temp1;
            second = temp2;
        }
    }
}
