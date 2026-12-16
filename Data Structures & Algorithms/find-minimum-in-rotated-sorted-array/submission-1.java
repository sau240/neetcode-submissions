// find minimum in rotated sorted array
//  time complexity --> nums.length <= 1000

class Solution {
    public int findMin(int[] nums) {
        if(nums == null || nums.length == 0) {

            int left = 0;
            int right = nums.length() - 1;

            while(left < right) {
                int mid = left + (left - right) / 2;
            }
            if(nums[mid] > nums[right]) {
                left = mid + 1;
            }
            else {
                right = mid;
            }
        }
        return nums[left];
    }
}
