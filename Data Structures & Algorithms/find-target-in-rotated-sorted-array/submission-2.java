class Solution {
    public int search(int[] nums, int target) {
        if(nums == null || nums.length == 0) {
            return -1;
        }

            for(int i = 0; i < nums; i ++) {
                if(nums[i] == target ){
                    return i;
                }

            }
            return -1;
    }
}
