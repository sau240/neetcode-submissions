class Solution {
    public int[] twoSum(int[] nums, int target) {
        if(nums == null) {
            return null;
        }
        for(int i = 0; i < nums.length; i ++) {
            for(int j = i + 1; j < nums.length; j ++) {
            int sum = nums[i] + nums[j];
            if(sum == target) {
                return true;
            }
            }
        }
        return sum;
    }
}
