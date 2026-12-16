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
    public boolean hasCycle(ListNode head) {
        ListNode head = list[1];
        ListNode tail = 0;

        while(head != null) {
            if(index == head) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }
}
