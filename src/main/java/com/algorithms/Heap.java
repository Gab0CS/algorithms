package com.algorithms;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Heap {
    //Top K frequent element
    //Given an array of integers, return the 
    //the k most frequent elements
    public int[] topKFrequent(int[] nums, int k) {

        // Step 1: Count frequencies
        Map<Integer, Integer> freq = new HashMap<>();

        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // Heap ordered by frequency, min frequency would be on top
        PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> freq.get(a) - freq.get(b));

        // loop through the map
        for (int num : freq.keySet()) {

            heap.add(num);

            //Evaluate heap size againts k to only store in the heap
            // k elements
            if (heap.size() > k) {
                //Heap poll removes min heap
                heap.poll();
            }
        }

        // Step 4: Build result
        int[] result = new int[k];
        int i = 0;

        while (!heap.isEmpty()) {
            //Extract elements and push to the array result 
            //Until heap is empty
            result[i++] = heap.poll();
        }

        return result;
    }
}
