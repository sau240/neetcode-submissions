class Solution {
    public Boolean hasDuplicate(int[] nums) {
        if (nums == null || nums.length == 0) {
            return false;
        }
        int first = nums[0];
        for (int i = nums[i + 1]; i <= nums.length - 1; i++) {
            if (first != nums[i]) {
                return false;
            }
            else {
                return true;
            } 
        }
        return true;
    }
}
