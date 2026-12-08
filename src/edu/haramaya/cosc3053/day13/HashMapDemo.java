
package edu.haramaya.cosc3053.day13;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {

    public static void main(String[] args) {

        // Create a HashMap
        Map<String, Integer> scores = new HashMap<>();

        // Store student IDs and scores
        scores.put("S101", 95);
        scores.put("S102", 88);

        // TODO 13.1: Demonstrate O(1) average-time key retrieval
        System.out.println("S101 Score: " + scores.get("S101"));

        // Demonstrate another retrieval
        System.out.println("S102 Score: " + scores.get("S102"));

        // Demonstrate checking whether a key exists
        System.out.println("Contains S101: " + scores.containsKey("S101"));

        // TODO 13.2: Explain HashMap treeification threshold
        System.out.println("\nHashMap Treeification:");
        System.out.println("When a bucket reaches 8 entries,");
        System.out.println("treeification may occur when the bucket");
        System.out.println("receives another entry, provided the table");
        System.out.println("capacity is at least 64.");
        System.out.println("Otherwise, HashMap may resize instead.");
    }
}

