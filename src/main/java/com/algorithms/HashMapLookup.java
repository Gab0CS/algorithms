package com.algorithms;

import java.util.HashMap;
import java.util.Map;

public class HashMapLookup {
    // Given an array of integers nums and an integer target, 
    // return indices of the two numbers such that they add up to target. 
    // You may assume that each input would have exactly one solution, and 
    // you may not use the same element twice. You can return the answer in any order. 
    public int[] TwoSum(int[]nums, int target){

        if(nums == null){
            return new int[]{};
        }
        
        Map<Integer, Integer> map =  new HashMap<>();
        for(int n = 0; n < nums.length; n++){
            int complement = target - nums[n];
            if(map.containsKey(complement)){
                return new int[]{n, map.get(complement)};
            }
            map.put(nums[n], n);
        }
        return new int[]{};
    }
}
