class Solution {
    public Boolean hasDuplicate(int[] nums) {
        if (nums == null || nums.length == 0) {
            return false;
        }
        int first = nums[0];
        for (int i = 0; i <= nums.length - 1; i++) {
            for(int j = i + 1; j < nums.length - 1; j ++) {
            if (nums[i] != nums[j]) {
                return false;
            }
            else {
                return true;
            } 
        }
   
    }
        return true;
    }
}
