class Solution {
    public int fun(String word1, String word2,int i,int j,int[][] dp){
        if(i==word1.length()||j==word2.length()){
            if(i==word1.length()){
                return word2.length()-j;
            }
            return word1.length()-i;
        }
        if(dp[i][j]!=-1)return dp[i][j];
        int ins=Integer.MAX_VALUE;
        int del=Integer.MAX_VALUE;
        int upd=Integer.MAX_VALUE;
        if(word1.charAt(i)==word2.charAt(j)){
            return dp[i][j]=fun(word1,word2,i+1,j+1,dp);
        }
        else{
            ins=1+fun(word1,word2,i,j+1,dp);
            del=1+fun(word1,word2,i+1,j,dp);
            upd=1+fun(word1,word2,i+1,j+1,dp);
            return dp[i][j]=Math.min(ins,Math.min(del,upd));
        }
    }
    public int minDistance(String word1, String word2) {
        int [][]dp=new int [word1.length()+1][word2.length()+1];
        for(int [] row :dp){
            Arrays.fill(row,-1);
        }
        return fun(word1,word2,0,0,dp);
    }
}