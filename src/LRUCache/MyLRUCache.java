package LRUCache;

import java.util.HashMap;
import java.util.Map;

public class MyLRUCache<K,V> {
    private Map<K,Node<K,V>> cache;
    private DoublyLinkedList<K,V> doublyLinkedList;
    private int capacity;

    MyLRUCache(int capacity){
        this.capacity=capacity;
        this.doublyLinkedList=new DoublyLinkedList<>();
        this.cache=new HashMap<>();
    }
    public V get(K key){
            if(!cache.containsKey(key)){
                return null;
            }
            Node<K,V> node =cache.get(key);
            this.doublyLinkedList.moveToFront(node);
            return node.value;
    }
    public void put(K key,V value){
        if(cache.containsKey(key)){
            Node<K,V> node=cache.get(key);
            node.value=value;
            doublyLinkedList.moveToFront(node);
        }
        else{
            if(cache.size()==capacity){
                Node<K,V> node=doublyLinkedList.removeLast();
                cache.remove(node.key);
            }
            Node<K,V> node=new Node<>(key,value);
            doublyLinkedList.addFirst(node);
            cache.put(key,node);

        }
    }
}
