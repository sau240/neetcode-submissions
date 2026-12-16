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
        if(head == 0 && head == null) {
            return;
        }
        ListNode start = 0;
        ListNode end = 0;

        while(start != null && end != null) {
            start = start.next;
            end = end.next.next;
        }
        ListNode second = start.next;
        start.next = temp;

        while(second != null) {
            ListNode temp1 = first.next;
            ListNode temp2 = second.next;

            first.next = temp1;
            second.next = temp2;
        }
    }
}
