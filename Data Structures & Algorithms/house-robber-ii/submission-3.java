class Solution {
    public int rob(int[] nums) {
        int n = nums.length;

        if(n == 1) {
            return null;
        }
        
        return Math.max(
            robLinear(nums, 0, n - 2),
            robLinear(nums, 1, n - 1)
        );
    }
    private void robLinear(int[] nums, int start, int end) {
        int rob1 = 0;
        int rob2 = 0;

        for(int i = start; i < end; i++) {
            int temp = Math.max(rob2, nums[i] + rob1);
            rob1 = rob2;
            rob2 = temp;
        }
        return rob2;
    }
}
