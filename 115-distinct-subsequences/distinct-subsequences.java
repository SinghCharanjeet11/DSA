class Solution {
    private static int solve(String s, String t, int i, int j, int[][] dp){
        if(j==t.length()){
            return 1;
        }
        if(i==s.length()){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(s.charAt(i)==t.charAt(j)){
            // Now we have 2 possibilities either to hold it or to skip it
            int take= solve(s, t, i+1, j+1, dp);
            int skip= solve(s, t, i+1, j, dp);
            return dp[i][j]=take+skip;
        }
        int skip= solve(s, t, i+1, j, dp);
        return dp[i][j]=skip;
    }
    public int numDistinct(String s, String t) {
        int[][] dp= new int[s.length()][t.length()];
        for(int[]i: dp){
            Arrays.fill(i, -1);
        }
        return solve(s,t, 0 , 0, dp);
    }
}