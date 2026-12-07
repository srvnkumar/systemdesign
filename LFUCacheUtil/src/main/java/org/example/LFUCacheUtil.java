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
        Node<T,V> value;
        DoublyLinkedList<T,V> next;
        DoublyLinkedList<T,V> prev;
        DoublyLinkedList(T key, Node<T,V> value){
            this.key = key;
            this.value = value;
        }
        DoublyLinkedList<T,V> head;
        DoublyLinkedList<T,V> tail;
        public void addFirst(T key, Node<T,V> node){
            DoublyLinkedList<T,V> doublyLinkedList = new DoublyLinkedList<>(key, node);
            if(head != null){
                doublyLinkedList.next = head.next;
                head.prev = doublyLinkedList;
            }else{
                tail = doublyLinkedList;
            }

            head = doublyLinkedList;
        }

        public void removeLast(){
            if(tail!=null){
                DoublyLinkedList<T,V> prev = tail.prev;
                if(prev != null){
                    prev.next = null;
                }else{
                    head = prev;
                    tail = prev;
                }
            }
        }
    }
    int minfrequency =1;
    Map<T,Node<T,V>> nodeMap = new HashMap<>();
    Map<Integer,DoublyLinkedList<T,Node<T,V>>> freqMap = new HashMap<>();


}
