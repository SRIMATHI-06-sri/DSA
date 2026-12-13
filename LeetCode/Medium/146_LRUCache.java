/**
 * Problem Link : https://leetcode.com/problems/lru-cache/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class LRUCache {
    class Node{
        int key,data;
        Node prev;
        Node next;
        Node(int key,int data){
            this.key=key;
            this.data=data;
        }
    }
    int capacity;
    HashMap<Integer,Node>mp;
    Node head;
    Node tail;

    public LRUCache(int capacity) {
        this.capacity=capacity;
        this.mp=new HashMap<>();
        head=new Node(0,0);
        tail=new Node(0,0);
        head.next=tail;
        tail.prev=head;
    }
    
    public int get(int key) {
        Node nn = mp.get(key);
        if(nn==null) return -1;
        remove(nn);
        addAtFront(nn);
        return nn.data;
    }
    
    public void put(int key, int value) {
        Node node = mp.get(key);
        if(node !=null){
            node.data=value;
            remove(node);
            addAtFront(node);
        }
        else{
            Node nn = new Node(key,value);
            mp.put(key,nn);
            addAtFront(nn);
            if(mp.size()>capacity){
                Node last=tail.prev;
                remove(last);
                mp.remove(last.key);
            }
        }
    }
    void remove(Node node){
        node.prev.next=node.next;
        node.next.prev=node.prev;
    }
    void addAtFront(Node node){
        node.next=head.next;
        node.prev=head;
        head.next.prev=node;
        head.next=node;

    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
