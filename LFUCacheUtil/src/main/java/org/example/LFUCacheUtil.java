package org.example;

import java.util.HashMap;
import java.util.Map;

public class LFUCacheUtil<T,V> {

    static class Node<T,V>{
        T key;
        V value;
        int frequency;
        Node(T key, V value){
            this.key = key;
            this.value = value;
            this.frequency = 1;
        }
    }

    static class DoublyLinkedList<T,V>{
        T key;
        V value;
        DoublyLinkedList<T,V> next;
        DoublyLinkedList<T,V> prev;
        DoublyLinkedList(T key, V value){
            this.key = key;
            this.value = value;
        }
    }
    int minfrequency =1;
    Map<T,Node<T,V>> nodeMap = new HashMap<>();
    Map<Integer,DoublyLinkedList<T,Node<T,V>>> freqMap = new HashMap<>();


}
