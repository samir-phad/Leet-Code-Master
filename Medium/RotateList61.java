class Solution {
    public ListNode rotateRight(ListNode head, int k) {

        if (head == null  head.next == null)
            return head;

        int len = 1;
        ListNode temp = head;

        while (temp.next != null) {
            temp = temp.next;
            len++;
        }

        k = k % len;   Important!

        while (k  0) {
            temp = head;

            while (temp.next.next != null) {
                temp = temp.next;
            }

            ListNode last = temp.next;
            temp.next = null;

            last.next = head;
            head = last;

            k--;
        }

        return head;
    }
} 