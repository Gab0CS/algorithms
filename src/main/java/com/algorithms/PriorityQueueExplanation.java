package com.algorithms;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;


public class PriorityQueueExplanation {

    public void explanation(){
        //Min element always on top
        PriorityQueue<Integer> minPq = new PriorityQueue<>();

        //Max element to be on top
        PriorityQueue<Integer> maxPq = new PriorityQueue<>(Collections.reverseOrder());

        //Order by frequency supossing we have a map with 
        //Frequency
        Map<Integer, Integer> freq = new HashMap<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> freq.get(a) - freq.get(b));


        //Insert 
        pq.add(5);
        pq.offer(3);

        //Remove element with highest priority
        pq.poll();
        // heap = [1,3,5]
        // poll()
        // heap = [3,5]


        //Peek ver elemento de mayor prioridad sin moverlo
        pq.peek();

        //Size del heap
        pq.size();

        pq.isEmpty();

    }
}
