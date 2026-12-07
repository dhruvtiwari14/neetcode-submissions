/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/
//check tnp book
class Solution {
    public Node copyRandomList(Node head) {
        //1-make zig-zag connections
        Node temp=head;
        while(temp!=null){
            Node agla = temp.next;

            Node nn = new Node(temp.val);

            temp.next=nn;
            nn.next=agla;
            temp=temp.next.next;
        }

        //2-connect randoms
        temp=head;
        while(temp!=null){
            if(temp.random!=null) temp.next.random = temp.random.next;
            temp=temp.next.next;
        }

        //3-remove zigzag and return duplicate one
        temp=head;
        if(temp==null) return null;
        Node dupHead=temp.next;
        Node x=temp.next;
        while(x!=null && x.next!=null){
           Node beechka = x.next;
           Node y=beechka.next;

           x.next=y;
           beechka.next=null;

           x=x.next;
        }
        return dupHead;
 
    }
}
