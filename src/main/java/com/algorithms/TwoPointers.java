package com.algorithms;

import java.util.HashSet;
import java.util.Set;

public class TwoPointers {

    //Given a string s, find the length of the longest 
    // substring without duplicate characters.
    public int lengthOfLongestSubstring(String s) {
        if(s == null){
            return 0;
        }
        int left = 0;
        int length = 0;
        Set<Character> set = new HashSet<>();
        for(int c = 0; c < s.length(); c++){

            //abcabcbb
            while(set.contains(s.charAt(c))){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(c));
            length = Math.max(length, c - left + 1);
        }
        return length;
    }
}