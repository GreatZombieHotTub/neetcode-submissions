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

        HashMap<Integer,ListNode> map=new HashMap<>();
        ListNode curr=head;
        int index=0;

        while(curr!=null){

             if(map.containsValue(curr)){
                return true;
            }
           
            map.putIfAbsent(index++, curr);
            curr=curr.next;



           

        }
         return false;
        
    }
}
