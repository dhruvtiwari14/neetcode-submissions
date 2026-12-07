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
        if(head==null) return;
        ListNode slow=head,fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode mid = slow;
        ListNode second = reverseList(mid.next);//new mid after reversal
        mid.next=null;

        ListNode x=head,y=second;

        while(y!=null){
            ListNode xAgla = x.next;
            ListNode yAgla = y.next;

            x.next=y;
            y.next=xAgla;

            x=xAgla;
            y=yAgla;
        }

        
    }

    public ListNode reverseList(ListNode head) {
        ListNode t1=head,t2=head,prev=null;
        while(t1!=null){
            t2=t1.next;
            t1.next=prev;
            prev=t1;
            t1=t2;
        }
        return prev;
    }
}
