package com.algorithms;

public class HorizontalScan {
    //Write a function to find the longest common prefix string amongst an array of strings.
    //If there is no common prefix, return an empty string ""
    public String longestCommonPrefix(String[] strs) {
        if(strs == null || strs.length == 0){
            return "";
        }

        //Initially we asum as the full prefix as the first word of the array
        String prefix = strs[0];
        //Start an iteration over the array strings
        for(int i = 1; i < strs.length; i++){

            //Initialize a variable to keep track of how many characters match
            //With the prefix
            int right = 0;
            //Define the limits between the word and the prefix, so we don't go
            //Our of bounds
            int limit = Math.min(prefix.length(), strs[i].length());
            //Iterate from the begin to the limit
            for(int j = 0; j < limit; j++){
                //If we found a character that match the same position increment rigth
                //If not, we break the for loop because we don't need to keep iterating
                if(prefix.charAt(j) == strs[i].charAt(j)){
                    right++;
                } else {
                    break;
                }
            }
            //Recalculate the prefix from the begining to the last saved position 
            //that we know there's a matching character
            prefix =  prefix.substring(0, right);
        }
        return prefix;
    }
}
