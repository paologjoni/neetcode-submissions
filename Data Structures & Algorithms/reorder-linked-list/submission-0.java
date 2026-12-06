class Solution {
    public void reorderList(ListNode head) {
        List<Integer> values = new ArrayList<>();

        ListNode cur = head;
        while (cur != null) {
            values.add(cur.val);
            cur = cur.next;
        }

        int length = values.size();

        int index = 1;
        for (int k = 0; k < values.size() / 2; k++) {
            values.add(index, values.remove(values.size() - 1));
            index += 2;
        }

        cur = head;
        for (int v : values) {
            cur.val = v;
            cur = cur.next;
        }
    }
}