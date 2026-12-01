class Solution {
    private static boolean solve(String s, String p, int i, int j, int[][]dp){
        if(i<0 && j<0){
            return true;
        }
        if(i>=0 && j<0){
            return false;
        }
        if(i<0 && j>=0){
            for(int k=0; k<=j; k++){
                if(p.charAt(k)!='*'){
                    return false;
                }
            }
            return true;
        }
        if(dp[i][j]!=-1){
            return dp[i][j]==1;
        }
        if(s.charAt(i)==p.charAt(j) || p.charAt(j)=='?'){
            dp[i][j]=solve(s, p, i-1, j-1, dp) ? 1: 0;
            return dp[i][j]==1;
        }
        if(p.charAt(j)=='*'){
            boolean take= solve(s, p, i-1, j, dp);
            boolean skip= solve(s, p, i, j-1, dp);
            dp[i][j]= (take || skip ) ? 1: 0;
            return dp[i][j]==1;
        }
        return dp[i][j]==0;


    }
    public boolean isMatch(String s, String p) {
        int m= s.length();
        int n= p.length();
        int[][] dp= new int[m][n];
        for(int[] i: dp){
            Arrays.fill(i, -1);
        }
        return solve(s, p, m-1, n-1, dp); 
    }
}