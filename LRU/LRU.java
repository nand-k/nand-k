package LLD_Practice.LRU;

public interface LRU<K,V> {
    public void addKey(K key,V value);
    public V getKey(K key);
}
