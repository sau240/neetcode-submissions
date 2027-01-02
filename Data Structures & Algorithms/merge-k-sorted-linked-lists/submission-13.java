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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists == null || lists.length == 0) {
            return null;
        }
        List<Integer> result = new ArrayList<>();
        for(int i = 0; i < lists.length; i ++) {
            ListNode temp = lists[i];
            while(temp != null) {
                result.add(temp.val);
                temp = temp.next;
            }
        }
        Collections.sort(result);

        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for(int val: result) {
            current.next = new ListNode(val);
            current = current.next;
        }
        return dummy.next;
    }
}
