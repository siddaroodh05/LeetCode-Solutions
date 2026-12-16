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
    public ListNode swapPairs(ListNode head) {

        ListNode curr=head;
        ListNode prevtail=null;
        if (head != null && head.next != null){
            head = head.next;
        }
         

        while(curr!=null && curr.next!=null){
            ListNode node1=curr;
            ListNode node2=curr.next;
            ListNode temp=curr.next.next;

            node2.next=node1;
            node1.next=temp;
            if(prevtail!=null){
                prevtail.next=node2;
            }
            prevtail=node1;
            curr=temp;

        }
  return head;
        
    }
}