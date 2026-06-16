package LLD_Practice.LRU;

public class Main {
    public static void main(String[] args) {
        LRU lru=new LRUImpl(3);
        LFU lfu=new LFUImpl(3);

        lfu.addKey(3,3);
        lfu.addKey("43",43);
        lfu.addKey("12",12);

        System.out.println(lfu.getKey(3));
        System.out.println(lfu.getKey(3));
        lfu.addKey(6,6);
        System.out.println(lfu.getKey("12"));
        System.out.println(lfu.getKey("12"));
        System.out.println(lfu.getKey("12"));
        lfu.addKey(7,7);
        System.out.println(lfu.getKey(7));
        System.out.println(lfu.getKey("3"));

        System.out.println(lfu.getKey("43"));


    }
}
