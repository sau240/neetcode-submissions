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
        if (lists == null || lists.length == 0) {
            return null;
        }

        List<Integer> result = new ArrayList<>();

        // Collect all values
        for (int i = 0; i < lists.length; i++) {
            ListNode temp = lists[i];

            while (temp != null) {
                result.add(temp.val);
                temp = temp.next;
            }
        }

        // Sort
        Collections.sort(result);

        // Build linked list
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        for (int i = 0; i < result.size(); i++) {
            current.next = new ListNode(result.get(i));

            current = current.next;
        }

        return dummy.next;
    }
}