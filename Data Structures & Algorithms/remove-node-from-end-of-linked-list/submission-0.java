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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp=head;
        int l=0;
        while(temp!=null){
            l++;
            temp=temp.next;
        }
        if(n==l) return head.next;//************

        temp=head;
        int i=0;
        int pos=l-n-1;
        while(i<pos){
            temp=temp.next;
            i++;
        }
        temp.next=temp.next.next;
        return head;
    }
}
