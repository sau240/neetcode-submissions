class Solution {
    public int[] countBits(int n) {
        int[] count = new count(n +1);
        for(int i = 0; i <= n; i ++) {
            count = count >> 1 + (count & 1);
        }
        return count;
    }
}
