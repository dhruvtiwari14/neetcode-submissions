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
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode dummy = new ListNode(-1);
        ListNode temp=dummy;

        PriorityQueue<ListNode> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.val,b.val));//min heap which compares node ke values

        for(int i=0;i<lists.length;i++){//initially place all heads to min heap
            if(lists[i]!=null) pq.add(lists[i]);
        }
        while(!pq.isEmpty()){
            ListNode min=pq.poll();
            ListNode nn = new ListNode(min.val);
            temp.next=nn;
            temp=temp.next;
            
            if(min.next!=null) pq.add(min.next);//add its next ele to min heap
        }
        return dummy.next;
      
    }
}
