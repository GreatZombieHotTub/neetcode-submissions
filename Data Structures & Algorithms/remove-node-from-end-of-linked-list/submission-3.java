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
// this time traverse list twice, once to find size of list

       ListNode curr=head;
       int N=0;
       while(curr!=null){
        N++;
        curr=curr.next;
       }

       int index=N-n;
       curr=head;

       if(index==0){
        head=head.next;
        return head;
       }

       for(int i=0; i<N; i++){
        if((i+1)==index){
            curr.next=curr.next.next;
            return head;
        }
        curr=curr.next;
       }
    return head;}
}
