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
        if(head.next==null || left==right) return head;

        ListNode dummy=new ListNode(0);
        dummy.next=head;

        ListNode res=dummy;
        for(int i=1;i<left;i++){
            res=res.next;
        }

        ListNode curr=res.next;
        for(int i=0;i<right-left;i++){
            ListNode nextnode=curr.next;
            curr.next=nextnode.next;
            nextnode.next=res.next;
            res.next=nextnode;
        }
        return dummy.next;
    }
}