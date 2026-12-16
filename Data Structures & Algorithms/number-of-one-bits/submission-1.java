class Solution {
    public int hammingWeight(int n) {
        int[] count = new int[32];

        while(n != 0) {
            n = n - ( n - 1);
            count ++;
        }
        return count;
    }
}
