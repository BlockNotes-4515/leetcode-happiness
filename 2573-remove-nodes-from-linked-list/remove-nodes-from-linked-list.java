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
    public ListNode removeNodes(ListNode head) {
        
        /*Bruete force approach
        //Creating the dummy node here
        ListNode dummy=new ListNode(0);
        dummy.next=head;

        ListNode curr=head;
        ListNode prev=dummy;
        while(curr!=null){
            ListNode temp=curr.next;
            boolean remove=false;
            while(temp!=null){
                if(temp.val>curr.val){
                    remove=true;
                    break;
                }
                temp=temp.next;
            }
            if(remove){
                prev.next=curr.next;
            }else{
                prev=curr;
            }
            curr=curr.next;
        }
        return dummy.next;
        */
        Stack<ListNode> st = new Stack<>();
        ListNode curr = head;
        // Traverse the linked list
        while (curr != null) {
            // Remove smaller nodes
            while (!st.isEmpty() &&
                   st.peek().val < curr.val) {
                st.pop();
            }
            st.push(curr);
            curr = curr.next;
        }
        // Reconstruct the linked list
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        for (ListNode node : st) {
            tail.next = node;
            tail = tail.next;
        }
        tail.next = null;
        return dummy.next;
    }
}