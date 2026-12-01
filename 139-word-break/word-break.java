class Solution {
    private static boolean solve(String s, int i, List<String> wordDict, int n, int[] dp){
        if(i==n ){
            return true;
        }
        if(dp[i]!=-1){
            return dp[i]==1;
        }
        for(int j=i+1; j<=n ; j++){
            if(wordDict.contains(s.substring(i,j))){
                if(solve(s, j, wordDict, n, dp)){
                    dp[i]=1;
                    return true;
                }
            }  
        }
        dp[i]=0;
        return false;

    }
    public boolean wordBreak(String s, List<String> wordDict) {
        int n= s.length();
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        return solve(s, 0, wordDict,n, dp);
        
    }
}