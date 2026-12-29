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
    public void reorderList(ListNode head) {

        if(head==null){
            return;
        }

        ListNode t1=head;
        ListNode t2=head;

        while(t2.next!=null && t2.next.next!=null){
            t1=t1.next;
            t2=t2.next.next;
        }

        

        //now we reverse starting from t1

        ListNode curr=t1.next;
        t1.next=null;
        ListNode prev=null;
        ListNode temp=null;

        while(curr!=null){
            temp=curr.next;
            curr.next=prev;

            prev=curr;
            curr=temp;
        }

        //now its reversed so we merge the 2 lists
        ListNode head1=prev;
        curr=head;

        while(head1!=null){
            temp=head1;
            head1=head1.next;
            temp.next=curr.next;
            curr.next=temp;
            curr=temp.next;

                }
        
    }
}
