class Solution {
    public int coinChange(int[] coins, int amount) {
        
        if(coins.length < 1 || amount == 0) {
            return 0;

            int count = 0;

            for(int i = 0; i < coins; i ++) {
                if(amount - coins[i] || dp[i] + dp[j] == amount) {
                    count ++;
                }
            }
        }
    }
}
