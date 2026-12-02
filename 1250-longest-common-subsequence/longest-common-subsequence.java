class Solution {
    private static int solve(String text1, String text2, int i, int j, int[][] dp){
        if(i<0 || j<0){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(text1.charAt(i)== text2.charAt(j)){
            return dp[i][j]=1+solve(text1, text2, i-1, j-1, dp);
        }
        int take1= solve(text1, text2, i-1, j, dp);
        int take2= solve(text1, text2, i, j-1, dp);
        return dp[i][j]=Math.max(take1, take2);

    }
    public int longestCommonSubsequence(String text1, String text2) {
        int m= text1.length();
        int n= text2.length();
        int[][] dp= new int[m][n];
        for(int[]i: dp){
            Arrays.fill(i, -1);
        }
        return solve(text1, text2, m-1, n-1, dp);
        
    }
}