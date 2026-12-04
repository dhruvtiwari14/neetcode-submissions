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
        ListNode t=head;
        Set<ListNode> set = new HashSet<>();
        while(t!=null){
            if(set.contains(t)) return true;
            set.add(t);
            t=t.next;
        }
        return false;
    }
}
