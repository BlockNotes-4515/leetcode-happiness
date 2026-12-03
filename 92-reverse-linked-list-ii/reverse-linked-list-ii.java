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
    public ListNode reverseBetween(ListNode head, int left, int right) {

        //Creating the formation of the dummy node here
        ListNode dummy=new ListNode(0);
        dummy.next=head;

        ListNode prev=dummy;

        for(int i=1;i<left;i++){
            prev=prev=prev.next;
        }
        //Marking the values of the current pointer here
        ListNode curr=prev.next;

        for(int i=0;i<(right-left);i++){
            ListNode next=curr.next;
            curr.next=next.next;
            next.next=prev.next;
            prev.next=next;
        }
        return dummy.next;
    }
}