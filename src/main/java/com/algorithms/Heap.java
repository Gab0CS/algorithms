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

    
    // You are given an integer array score of size n, where score[i] is the score of the ith athlete 
    // in a competition. All the scores are guaranteed to be unique.

    // The athletes are placed based on their scores, where the 1st place 
    // athlete has the highest score, the 2nd place athlete has the 2nd highest score, 
    // and so on. The placement of each athlete determines their rank:
    public String[] findRelativeRanks(int[] score) {
        String answer[] = new String[score.length];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) ->b[0]-a[0]);
        for(int i = 0; i < score.length; i++){
            pq.offer(new int[]{score[i], i});
        }
        // pq = [10.0,9.1,8.2,4.3,3.4]
        int rank = 1;
        while(!pq.isEmpty()){
            int[] athlete = pq.poll();
            int index = athlete[1];

            if(rank == 1){
                answer[index] = "Gold Medal";
            } else if(rank == 2){
                answer[index] = "Silver Medal";
            } else if(rank == 3){
                answer[index] = "Bronze Medal";
            } else {
                answer[index] = String.valueOf(rank);
            }
            rank++;
        }
        return answer;
    }
    
    // public ListNode mergeKLists(ListNode[] lists) {
        
    // }
}

