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
    public boolean hasCycle(ListNode head) {

        HashSet<ListNode> map=new HashSet<>();
        ListNode curr=head;
        //int index=0;

        while(curr!=null){

             if(map.contains(curr)){
                return true;
            }
           
            map.add(curr);
            curr=curr.next;



           

        }
         return false;
        
    }
}
