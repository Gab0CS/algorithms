package com.algorithms;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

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
    
    public int nthUglyNumber(int n) {

        //min heap by default
        PriorityQueue<Long> pq = new PriorityQueue<>();
        //Set to avoid duplicated numbers
        Set<Long> seen = new HashSet<>();

        //Insert the first ugly number
        pq.offer(1L);
        seen.add(1L);

        //Variable to save the result
        long ugly = 1;

        //Execute this from 0 to nth ugly number
        for(int i = 0; i < n; i++){

            //This will allways cut the shortest number
            ugly = pq.poll();

            //If x is ugly then next2, 3 and 5 would also be
            long next2 = ugly * 2;
            long next3 = ugly * 3;
            long next5 = ugly * 5;

            //If the number doesnt exists, then will be added            
            if(seen.add(next2)) pq.offer(next2);
            if(seen.add(next3)) pq.offer(next3);
            if(seen.add(next5)) pq.offer(next5);
        }
        //Return the last number of the queue we extracted
        return (int) ugly;
    }

    public int minMeetingRooms(int[][] intervals){
        if(intervals.length == 0) return 0;
        
        PriorityQueue<Integer> pq = new PriorityQueue<>();    
        pq.offer(intervals[0][1]);
        Arrays.sort(intervals, (a,b) -> a[0]-b[0]);
        for (int i = 1; i < intervals.length; i++) {
            int start = intervals[i][0];
            int end = intervals[i][1];

            if(start >= pq.peek()){
                pq.poll();
            }

            pq.offer(end);
        }
        return pq.size();
        
    }
}

