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

        List<ListNode> arr=new ArrayList<>();

        ListNode curr=head;
        while(curr!=null){
            arr.add(curr);
            curr=curr.next;
        }

        int i=0;
        int n=arr.size();
        while(i<n/2){
            arr.get(n-1-i).next=arr.get(i).next;
            arr.get(i).next=arr.get(n-i-1);
            i++;
        }

        arr.get(i).next=null;


        
    }
}
