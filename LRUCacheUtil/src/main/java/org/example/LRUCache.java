package org.example;

import java.util.HashMap;
import java.util.Map;

public class LRUCache <T,V> {

    static class Node<T,V> {
        T key;
        V value;
        Node<T,V> next;
        Node<T,V> prev;

        public Node(T key, V value) {
            this.key = key;
            this.value = value;
        }
    }
    Map<T,Node<T,V>> hashMap = new HashMap<>();
    Node<T,V> head;
    Node<T,V> tail;
    private final int limit;
    public LRUCache(int limit,T t, V v){
        this.limit = limit;
        head = new Node<>(t, v);
        tail = new Node<>(t,v);
        head.next = tail;
        tail.prev = head;
    }
    public void put(T key, V value){
        if(limit <= 0){
            return;
        }
        if(hashMap.containsKey(key)){
            Node<T,V> node = hashMap.get(key);
            node.value = value;
            remove(node);
            insertAtFirst(node);
            return;
        }
        if(hashMap.size()== limit){
            T keyv = tail.prev.key;
            remove(tail.prev);
            hashMap.remove(keyv);
        }
        Node<T,V> node = new Node<>(key,value);
        insertAtFirst(node);
        hashMap.put(key,node);
    }

    public V get(T key) throws Exception {
        if(!hashMap.containsKey(key)){
            throw new Exception("Key not available");
        }
        V value = hashMap.get(key).value;
        remove(hashMap.get(key));
        insertAtFirst(hashMap.get(key));
        return value;
    }
    private void remove(Node<T,V> node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insertAtFirst(Node<T,V> node){
        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;

    }


}
