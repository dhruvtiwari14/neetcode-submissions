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
