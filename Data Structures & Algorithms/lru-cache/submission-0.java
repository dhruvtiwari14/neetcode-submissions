class Node{
    int key,val;
    Node prev,next;
    Node(int key,int val){
        this.key=key;
        this.val=val;
    }
}
class LRUCache {
    Map<Integer,Node> map;//global declaration
    Node head,tail;
    int capacity;

    public LRUCache(int capacity) {//this is a constructor,declare global,initialise here
        this.capacity = capacity;
        map = new HashMap<>();
        head = new Node(-1,-1);
        tail = new Node(-1,-1);

        head.next=tail;
        tail.prev=head;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)) return -1;
        else{
            Node nn = map.get(key);
            deleteNode(nn);
            addAfterHead(nn);
            return nn.val;
        }
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){//case 1
           Node nn = map.get(key);
           deleteNode(nn);
           addAfterHead(nn);
           nn.val=value;
        }
       else if(!map.containsKey(key) && map.size()<capacity){//case 2
           Node nn = new Node(key,value);
           addAfterHead(nn);
           map.put(key,nn);
        }
        else if(!map.containsKey(key) && map.size()==capacity){//case 3 ***
           Node lru = tail.prev;
           deleteNode(lru);
           map.remove(lru.key);

           Node nn = new Node(key,value);
           addAfterHead(nn);
           map.put(key,nn);
        }

    }

    public void addAfterHead(Node node){
        Node headNxt = head.next;
        head.next=node;
        node.prev=head;

        node.next=headNxt;
        headNxt.prev=node;
    }

    public void deleteNode(Node node){
        node.prev.next=node.next;
        node.next.prev=node.prev;

        node.next=null;
        node.prev=null;
    }
}