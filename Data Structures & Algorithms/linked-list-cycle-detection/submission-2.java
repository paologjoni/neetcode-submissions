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
        while (head != null && head.next != null) {
            if (head.next.val!=-1001) {
                head.val = -1001;
                head = head.next;
            } else {
                return true;
            }
        }
        return false;
    }
}
