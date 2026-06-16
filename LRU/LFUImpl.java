package LLD_Practice.LRU;

import java.util.HashMap;

public class LFUImpl<K,V> implements LFU<K,V> {

    private final int size;

    private final HashMap<K, Node<K,V>> keyNodeMap;
    private final HashMap<K, Integer> keyFreqMap;
    private final HashMap<Integer, LRUImpl<K,V>> freqLFUMap;

    private int minFreq;

    public LFUImpl(int size) {
        this.size = size;

        keyNodeMap = new HashMap<>();
        keyFreqMap = new HashMap<>();
        freqLFUMap = new HashMap<>();

        minFreq = 0;
    }

    @Override
    public void addKey(K key, V value) {

        if (size == 0) return;

        // Update existing key
        if (keyNodeMap.containsKey(key)) {
            Node<K,V> node = keyNodeMap.get(key);
            node.value = value;
            increaseFreq(key);
            return;
        }

        // Evict LFU
        if (keyNodeMap.size() >= size) {

            LRUImpl<K,V> lru = freqLFUMap.get(minFreq);

            K removedKey = lru.removeFirstNode();

            keyNodeMap.remove(removedKey);
            keyFreqMap.remove(removedKey);
        }

        Node<K,V> node = new Node<>(key, value);

        keyNodeMap.put(key, node);
        keyFreqMap.put(key, 1);

        freqLFUMap.computeIfAbsent(
                1,
                k -> new LRUImpl<>(size)
        );

        freqLFUMap.get(1).addNodeAtEnd(node);

        minFreq = 1;
    }

    @Override
    public V getKey(K key) {

        if (!keyNodeMap.containsKey(key))
            return null;

        Node<K,V> node = keyNodeMap.get(key);

        increaseFreq(key);

        return node.value;
    }

    private void increaseFreq(K key) {

        Node<K,V> node = keyNodeMap.get(key);

        int freq = keyFreqMap.get(key);

        LRUImpl<K,V> currentBucket = freqLFUMap.get(freq);

        currentBucket.removeNode(node);

        // if old bucket becomes empty
        if (freq == minFreq && currentBucket.getSize()==0) {
            minFreq++;
        }

        freq++;

        keyFreqMap.put(key, freq);

        freqLFUMap.computeIfAbsent(
                freq,
                k -> new LRUImpl<>(size)
        );

        freqLFUMap.get(freq).addNodeAtEnd(node);
    }
}