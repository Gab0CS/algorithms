package com.algorithms;

import java.util.HashSet;
import java.util.Set;

public class HashSetLookUp {
    //Given an unsorted array of integers nums, return the length of the 
    // longest consecutive elements sequence.
    //You must write an algorithm that runs in O(n) time.       
    public int longestConsecutive(int[] nums) { 
        //Check for nullicity and array with length of 0 doesnt work also       
        if(nums == null || nums.length == 0){
            return 0;
        }
        //Set to use property of not accepting duplicates
        Set<Integer> set = new HashSet<>();
        //max to keep traking the 
        int max = 0;
        //Fill the set with the values of the nums array
        for(int i = 0; i < nums.length; i++){
            set.add(nums[i]);
        }
        //Now a for to iterate over the set
        for(int n: set){
            //If set do not contains n - 1 that means n is a start of 
            //a possible sequence
            if(!set.contains(n - 1)){
                //Initialize the beginf of our sequence as current
                int current = n;
                //As we have a first element, the length therefore is 1
                int length = 1;
                //Now, inside the iteration, again we are going to check
                //how long is the sequence, while this happens increment
                //the length and the current value
                while(set.contains(current + 1)){
                    length++;
                    current++;
                }
                //This is to keep track of the maximum length of sequence, comparing 
                //the obtained length for the while and the last saved max
                max = Math.max(max, length);
            }
        }
        return max;
    }
}