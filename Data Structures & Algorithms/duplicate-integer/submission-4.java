class Solution {
    public Boolean hasDuplicate(int[] nums) {
        if (nums == null || nums.length == 0) {
            return false;
        }
        int first = nums[0];
        for (int i = 0; i <= nums.length - 1; i++) {
            if (first != nums[i]) {
                return false;
                 i++;
            }
           
            else {
                return true;
            } 
        }
    }
}
