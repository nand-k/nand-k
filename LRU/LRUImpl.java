package LLD_Practice.LRU;

import java.util.HashMap;

public class LRUImpl<K,V> implements LRU<K,V>{
    int size;
    private Node<K,V> head;
    private Node<K,V> tail;
    private HashMap<K,Node<K,V>> mp;


    public LRUImpl(int size)
    {
        this.size=size;
        head=new Node<>();
        tail=new Node<>();
        head.next=tail;
        tail.prev=head;
        this.mp=new HashMap<>();
    }

    @Override
    public void addKey(K key, V value) {
        Node<K,V> node=null;
        if(mp.containsKey(key))
        {
            node=mp.get(key);
            node.value=value;
            removeNode(node);
        }
        else if(mp.size()>=size) removeFirstNode();
        if(node==null) node= new Node<>(key, value);
        addNodeAtEnd(node);
        mp.put(key,node);
        System.out.println("Added the key:{} value:{} to cache"+key+" "+node.value);

    }

    @Override
    public V getKey(K key) {
        if(mp.containsKey(key))
        {
            Node<K,V> node=mp.get(key);
            removeNode(node);
            addNodeAtEnd(node);
            return node.value;
        }
        return null;
    }

     public void removeNode(Node<K,V> node)
    {
        node.prev.next=node.next;
        node.next.prev=node.prev;
    }
    void addNodeAtEnd(Node<K,V> node)
    {
        Node<K,V> tmp=tail.prev;
        tail.prev=node;
        node.next=tail;
        node.prev=tmp;
        node.prev.next=node;

    }
    K removeFirstNode()
    {
        K removedKey=head.next.key;
        mp.remove(head.next.key);
        head.next=head.next.next;
        if(head.next!=null) head.next.prev=head;
        return removedKey;
    }

    public int getSize() {
        return head.next==tail?0:1;
    }
}
