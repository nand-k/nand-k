package LLD_Practice.LRU;

public class Node <K,V>{
    protected K key;
    protected V value;
    protected Node<K,V> next;
    protected Node<K,V> prev;

    public Node(K key, V value) {
        this.key=key;
        this.value=value;
        prev=null;
        next=null;
    }

    public Node() {
        key=null;
        value=null;
        prev=null;
        next=null;
    }
}
