class Solution {
    public int longestConsecutive(int[] nums) {
         Set<Integer> set = new HashSet<>();

         int max = 0;
         for(int num: set) {
            if(!set.contains(num-1)) {
                int currentSum = num;
                int currentStreak = 1;
            }
            while(set.contains(currentStreak)) {
                currentStreak ++;
                currentNum ++;
            }
            maxLength = Math.max(maxLength, currentStreak);
         }
    }
}
