package com.example.springboot.hashmapvsconcurrenthashmap;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class HashMapVsConcurrentHashMapExample {
    public static void main(String[] args) {

        // ============ HashMap: not thread-safe ============
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("a", 1);
        hashMap.put(null, 0); // allowed: one null key
        System.out.println("HashMap: " + hashMap);

        // ============ ConcurrentHashMap: thread-safe ============
        Map<String, Integer> concurrentMap = new ConcurrentHashMap<>();
        concurrentMap.put("a", 1);
        try {
            concurrentMap.put(null, 0); // not allowed
        } catch (NullPointerException e) {
            System.out.println("ConcurrentHashMap rejects null key: NullPointerException");
        }
        System.out.println("ConcurrentHashMap: " + concurrentMap);
    }
}

//HashMap → H = Home → One person uses it (single thread).
//ConcurrentHashMap → C = Crowd → Many people use it safely (multiple threads).