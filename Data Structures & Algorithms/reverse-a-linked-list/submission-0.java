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
    public ListNode reverseList(ListNode head) {
        List<Integer> values = new ArrayList<>();
        while (head!=null) {
            values.add(head.val);
            head = head.next;
        }

        Collections.reverse(values);

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        for (Integer v : values) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }

        return dummy.next;
    }
}
