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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ListNode result=new ListNode();
        ListNode curr=result;
        int carry=0;

        while(l1!=null || l2!=null){
            int v1=(l1!=null)?l1.val:0;
            int v2=(l2!=null)?l2.val:0;

            int dig=v1+v2+carry;
            ListNode temp=new ListNode(dig%10,null);
            curr.next=temp;
            carry=dig/10;

            curr=curr.next;
            l1=(l1!=null)?l1.next:null;
            l2=(l2!=null)?l2.next:null;
                       

        }

        if(carry==1){
            ListNode temp=new ListNode(1,null);
            curr.next=temp;
        }
        
        return result.next;
    }
}
