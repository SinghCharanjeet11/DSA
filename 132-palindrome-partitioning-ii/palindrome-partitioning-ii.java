class Solution {
    private static boolean isPalindrome(int left, int right, String s){
        while(left<=right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    private static int solve(int i, int n, String s, int[] dp){
        if(i==n){
            return 0;
        }
        if(dp[i]!=-1){
            return dp[i];
        }
        int minCost= Integer.MAX_VALUE;
        for(int j=i; j<n; j++){
            if(isPalindrome(i, j, s)){
                int cost= 1+ solve(j+1, n, s, dp);
                minCost= Math.min(cost, minCost);
            }
        }
        return dp[i]=minCost;
    }
    public int minCut(String s) {
        int n=s.length();
        int[] dp= new int[n];
        Arrays.fill(dp, -1);

        return solve(0, n, s, dp)-1;
        
    }
}
