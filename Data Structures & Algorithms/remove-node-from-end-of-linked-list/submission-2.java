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
    public ListNode removeNthFromEnd(ListNode head, int n) {
/*
        if(head.next==null && n==1){
            head=null;
            return head;
        }

        if(head.next.next==null && n==2){
            head=head.next;
            return head;
        }
*/
        ListNode p1=head;;
        ListNode p2=head;

       for(int i=0; i<n; i++){
        p2=p2.next;
       }

       if(p2==null){
        head=head.next;
        return head;
       }

       while(true){
        p2=p2.next;

        if(p2==null){
            ListNode temp=p1.next;
            p1.next=p1.next.next;
            temp=null;
            return head;
        }

        p1=p1.next;
       }




    }
}
