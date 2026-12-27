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

        if (list1 == null) return list2;
        if (list2 == null) return list1;

        ListNode head=null;
        ListNode curr;

            if(list1.val<list2.val && list1!=null){
                head=list1;
                list1=list1.next;
            }
            else if(list1.val>=list2.val && list2!=null){
                head=list2;
                list2=list2.next;
            }
               
        
        //curr=head.next; THIS TAKES THE LIST NODE THATS THERE AFTER HEAD
        curr=head;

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

        /*while(list2!=null){
            curr=list2;
            list2=list2.next;
            curr=curr.next;
        }

        while(list1!=null){
            curr=list1;
            list1=list1.next;
            curr=curr.next;
        }

        return head;*/

        curr.next = (list1 != null) ? list1 : list2;
        return head;


    }
}