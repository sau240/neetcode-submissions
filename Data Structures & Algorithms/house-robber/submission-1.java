class Solution {
    public int rob(int[] nums) {
        List<Integer> result = new ArrayList<>();


        dp[1] = 0;
        dp[2] = 0;

        for(int i = 0; i < nums.length; i ++) {
            int temp = Math.max(nums+1, dp[1] + 1, dp[2]);
            dp[1] = dp[2];
            dp[2] = temp;
        }
        return dp[2];
    }
}
