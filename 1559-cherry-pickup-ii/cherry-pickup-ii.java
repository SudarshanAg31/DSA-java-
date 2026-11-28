class Solution {
    public int fun(int[][]grid,int i,int j1,int j2,int [][][]dp){
        if(i==grid.length){
            return 0;
        }
        if (dp[i][j1][j2] != -1) {
            return dp[i][j1][j2];
        }
        int max=Integer.MIN_VALUE/2;
        for(int k=j1-1;k<=j1+1;k++){
            for(int l=j2-1;l<=j2+1;l++){
                if (k < 0 || k >= grid[0].length ||l < 0 || l >= grid[0].length) {
                    continue;
                }
                int gain=0;
                if(k==l){
                gain=grid[i][k];
                }
                else{
                gain=grid[i][k]+grid[i][l];
                }
                max=Math.max(max,gain+fun(grid,i+1,k,l,dp));
            }
        }
        return dp[i][j1][j2]=max;
    }
    public int cherryPickup(int[][] grid) {
       int start=grid[0][0]+grid[0][grid[0].length-1];
       int [][][]dp=new int [grid.length+1][grid[0].length+1][grid[0].length+1];
       for (int[][] a : dp) {
            for (int[] b : a) {
                Arrays.fill(b, -1);
            }
       }
       return start+fun(grid,1,0,grid[0].length-1,dp);
    }
}