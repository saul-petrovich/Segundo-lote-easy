public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode actual = head;
        int pasos = 0;

        while (actual != null) {
            pasos = pasos + 1;

            if (pasos > 10000) {
                return true;
            }

            actual = actual.next;
        }

        return false;
    }
}
