package com.algorithms;

public class DFS {
    
    //Given an m x n 2D binary grid grid which represents a map of '1's (land) and '0's (water), 
    // return the number of islands.
    //An island is surrounded by water and is formed by connecting adjacent lands horizontally or 
    // vertically. You may assume all four edges of the grid are all surrounded by water.
    public int numIslands(char[][] grid) {
        //First review nullicity and length
        if(grid == null || grid.length == 0){
            return 0;
        }
        // initialize the size of our grid and the number of islands
        int rows = grid.length;
        int cols = grid[0].length;
        int islands = 0;

        //Iterate through the grid to find islands
        for(int r = 0; r < rows; r++){
            for(int c = 0; c < cols; c++){
                //if there's an island present we are going to call
                //A DFS function to check for neighbors
                if(grid[r][c] == '1'){
                    islands++;
                    dfs(grid, r, c);
                }
            }
        }
        return islands;
    }
    //DFS function to mark as visited neighbors of 
    // the island
    private void dfs(char[][] grid, int r, int c){
        //Review the limits of the cell we are passing
        if(c < 0 || r < 0 || r >= grid.length || c >= grid[0].length){
            return;
        }
        //Also if the cell we are is 0 the is part of sea
        if(grid[r][c] == '0'){
            return;
        }
        //The intention of this is to mark it as visited
        grid[r][c] = '0';

        //Recursively check for the neighbors of the cell
        dfs(grid, r + 1, c);
        dfs(grid, r - 1, c);
        dfs(grid, r, c + 1);
        dfs(grid, r, c - 1);

    }
}
