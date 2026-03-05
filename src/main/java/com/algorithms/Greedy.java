package com.algorithms;

public class Greedy {
    //You are given an array prices where prices[i] is the 
    // price of a given stock on the ith day.
    //You want to maximize your profit by choosing a single day to 
    // buy one stock and choosing a different day in the future to sell that stock.
    //Return the maximum profit you can achieve from this transaction. 
    // If you cannot achieve any profit, return 0.
    
    public int maxProfit(int[] prices) {
        //We first check for nullicity and length
        if(prices == null || prices.length == 0){
            return 0;
        }

        //Initialize maxProfit variable, we will be tracking it through loop
        int maxProfit = 0;
        //Initialize minPrice as the first element of prices
        int minPrice = prices[0];
        for(int i = 0; i < prices.length; i++){
            //If the current price is minor that our actual min price, if it, we reassing the min
            //to te current price
            if(prices[i] < minPrice){
                minPrice = prices[i];
            } else {
                //we calculate the profit according to the actual value and the min price
                int profit = prices[i] - minPrice;
                //later calculate the maxProfit, between the actual profit and the maxProfit saved;
                maxProfit = Math.max(maxProfit, profit);
            }
        }
        return maxProfit;

    }

}
