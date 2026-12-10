class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode actual = head;

        while (actual != null && actual.next != null) {
            if (actual.val == actual.next.val) {
                actual.next = actual.next.next;
            } else {
                actual = actual.next;
            }
        }

        return head;
    }
}
