class Solution {
    private static int solve(int idx, int[] coins, int amount, int[][] dp){
        if(idx==0){
            if(amount%coins[0]==0){
                return amount/coins[0];
            }
            return 1_000_000_000;
        }
        if(dp[idx][amount]!=-1){
            return dp[idx][amount];
        }

        // We are going with take and not take approach
        int take=1000000000;
        int skip= solve(idx-1, coins, amount, dp);
        if(coins[idx]<=amount){
            take= 1 + solve(idx, coins, amount-coins[idx], dp);
        }
        return dp[idx][amount]=Math.min(take, skip);
    }
    public int coinChange(int[] coins, int amount) {
        int n= coins.length;
        int[][] dp= new int[n][amount+1];
        for(int[] i: dp){
            Arrays.fill(i, -1);
        }
        int result=solve(n-1, coins, amount, dp);
        return (result>=1_000_000_000? -1 : result);
        
    }
}