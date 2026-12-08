class Solution {
    private static int solve(int i, int j, int[] arr, int[][] dp){
        if(i>j){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int mini= 1_000_000_000;
        for(int idx=i; idx<=j; idx++){
            int cost= arr[j+1] - arr[i-1] + solve(i, idx-1, arr, dp)+ solve(idx+1, j, arr, dp);
            mini= Math.min(mini, cost);
        }
        return dp[i][j]=mini;
    }
    public int minCost(int n, int[] cuts) {
        int m= cuts.length;
        int[] arr = new int[m + 2];

        arr[0] = 0;
        arr[m + 1] = n;

        for (int i = 0; i < m; i++) {
            arr[i + 1] = cuts[i];
        }

        Arrays.sort(arr);
        int[][] dp= new int[m+1][m+1];
        for(int[] i: dp){
            Arrays.fill(i, -1);
        }
        return solve(1, m, arr, dp);
        
    }
}