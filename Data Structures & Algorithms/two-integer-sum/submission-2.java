class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        for (int i = 0; i <= nums.length; i ++) {
            
            int count = nums[i] + nums[j];
            if (count == target) {
                return count;
            }
        }
        return count;
    }
}
