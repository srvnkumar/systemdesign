package org.example;

import org.junit.jupiter.api.Assertions;

class LRUCacheTest {



    @org.junit.jupiter.api.Test
    void show() throws Exception {
        LRUCache<Integer,Integer> lruCache = new LRUCache<>(5,0,0);
        lruCache.put(1,1);
        lruCache.put(2,2);
        Assertions.assertEquals(lruCache.get(2), 2);
    }
    @org.junit.jupiter.api.Test
    void show1() throws Exception {
        LRUCache<Integer,Integer> lruCache = new LRUCache<>(5,0,0);
        lruCache.put(1,1);
        lruCache.put(2,2);
        Assertions.assertEquals(lruCache.get(1), 1);
    }

    @org.junit.jupiter.api.Test
    void show3() {
        LRUCache<Integer,Integer> lruCache = new LRUCache<>(5,0,0);
        lruCache.put(1,1);
        lruCache.put(2,2);
        Assertions.assertThrows(Exception.class,()->lruCache.get(3));
    }

    @org.junit.jupiter.api.Test
    void show4() {
        LRUCache<Integer,Integer> lruCache = new LRUCache<>(5,0,0);
        lruCache.put(1,1);
        lruCache.put(2,2);
        lruCache.put(3,2);
        lruCache.put(4,2);
        lruCache.put(5,2);
        lruCache.put(6,2);
        Assertions.assertThrows(Exception.class,()->lruCache.get(1));
    }
}