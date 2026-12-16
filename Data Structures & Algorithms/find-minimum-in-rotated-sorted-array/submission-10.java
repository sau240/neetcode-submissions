class Solution {
    public int findMin(int[] nums) {
        
        ArrayList <Integer> result = new ArrayList<>();
        if(nums.length == 0) {
            return "";
        }
        
        for(int i = 0; i< nums.length; i++) {
            result = Math.MIN_VALUE(nums);
        }
        return result;
    }
}
