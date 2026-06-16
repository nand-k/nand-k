package LLD_Practice.LRU;

public interface LFU<K,V> {
    public void addKey(K key,V value);
    public V getKey(K key);
}
