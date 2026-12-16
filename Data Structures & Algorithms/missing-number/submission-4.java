class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int count = 0;
        int expected = n * (n + 1) / 2;

        for(int no: nums) {
            count += no;
        }
        return expected - count;
    }
}
