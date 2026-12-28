class Solution {
    public void reorderList(ListNode head) {
        if (head == null || head.next == null) return;

        ListNode t1 = head;
        ListNode t2 = head;

        // Find the last node of the first half.
        while (t2.next != null && t2.next.next != null) {
            t1 = t1.next;
            t2 = t2.next.next;
        }

        ListNode curr = t1.next;
        t1.next = null; // Cut the list into two separate halves.

        // Reverse the second half.
        ListNode prev = null;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // Alternate nodes from the two halves.
        ListNode head1 = prev;
        curr = head;

        while (head1 != null) {
            ListNode temp = curr.next;
            ListNode next = head1.next;

            curr.next = head1;
            head1.next = temp;

            curr = temp;
            head1 = next;
        }
    }
}