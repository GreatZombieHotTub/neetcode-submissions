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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        //better solution would be to use a dummy node

        if (list1 == null) return list2;
        if (list2 == null) return list1;

        ListNode head=new ListNode();
        ListNode curr=head;

        while(list1!=null && list2!=null){
            if(list1.val<=list2.val){
                curr.next=list1;
                list1=list1.next;
            }
            else{
                curr.next=list2;
                list2=list2.next;
            }
            curr=curr.next;
        }

        curr.next=(list1!=null)? list1:list2; //if list2 is also null then curr.next will just be nulll which is what it was anyway

        return head.next;
    }
}