package HashMap;

import java.util.*;

public class HashMapImplementation {

    public static class MyHashMap<K, V>{

        public static final int DEFAULT_CAPACITY = 4;
        public static final float LOAD_FACTOR = 0.75f;

        private class Node{
            K key;
            V value;

            Node(K key, V value){
                this.key = key;
                this.value = value;
            }
        }

        private int n;
        private LinkedList<Node>[] buckets;

        public int size(){
            return n;

        }

        public int capacity(){
            return buckets.length;
        }
        public float load(){
            return (n * 1.0f) / buckets.length;
        }
        private void rehash(){
            LinkedList<Node>[] oldBuckets = buckets;
            initBuckets((oldBuckets.length) * 2);
            n = 0;
            for(var bucket : oldBuckets){
                for(var node : bucket){
                    put(node.key, node.value);
                }
            }
        }

        private void initBuckets(int N){
            buckets = new LinkedList[N];
            for(int i = 0; i < buckets.length; i++){
                buckets[i] = new LinkedList<>();
            }
        }

        public MyHashMap(){
            initBuckets(DEFAULT_CAPACITY);
        }

        private int HashFunc(K key){
            int hc = key.hashCode();
            return (Math.abs(hc)) % buckets.length;
        }

        private int searchInBucket(LinkedList<Node> ll, K key){
            for(int i = 0; i < ll.size(); i++){
                if(ll.get(i).key.equals(key)){
                    return i;
                }
            }
            return -1;
        }

        public void put(K key, V value){
            int bi = HashFunc(key);
            LinkedList<Node> currBucket = buckets[bi];
            int ei = searchInBucket(currBucket, key);

            if(ei == -1){
                Node node = new Node(key, value);
                currBucket.add(node);
                n++;
            }
            else{
                Node currNode = currBucket.get(ei);
                currNode.value = value;
            }
            if(n >= buckets.length * LOAD_FACTOR){
                rehash();
            }

        }
        public V get(K key){
            int bi = HashFunc(key);
            LinkedList<Node> currBucket = buckets[bi];
            int ei = searchInBucket(currBucket, key);
            if(ei != -1){
                Node currNode = currBucket.get(ei);
                return currNode.value;
            }
            else{
                return null;
            }
        }
        public V remove(K key){
            int bi = HashFunc(key);
            LinkedList<Node> currBucket = buckets[bi];
            int ei = searchInBucket(currBucket, key);
            if(ei != -1){
                Node currNode = currBucket.get(ei);
                V val = currNode.value;
                currBucket.remove(ei);
                n--;
                return val;
            }
            return null;
        }

    }
    public static void main(String[] args) {
        MyHashMap<String, Integer> mp = new MyHashMap<>();

        System.out.println("Testing put!");
        mp.put("Lakva", 1);
        mp.put("Shera", 2);

        System.out.println("Capacity Testing : " + mp.capacity());
        System.out.println("Load Factor Testing : " + mp.load());

        mp.put("BhigiBilli", 3);
        mp.put("a", 17);
        mp.put("b", 19);

        System.out.println("Testing Size : " + mp.size());

        System.out.println(mp.get("a"));
        System.out.println(mp.get("b"));

        mp.put("BhigiBilli", 300);
        System.out.println("Testing Size : " + mp.size());

        System.out.println(mp.get("BhigiBilli"));
        System.out.println(mp.get("Lakva"));
        System.out.println(mp.get("Shera"));
        System.out.println(mp.get("Unknown"));

        System.out.println(mp.remove("BhigiBilli"));
        System.out.println(mp.remove("Kareja"));
        System.out.println("Testing Size : " + mp.size());

        System.out.println("Capacity Testing : " + mp.capacity());
        System.out.println("Load Factor Testing : " + mp.load());

    }
}
