class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for(int n: nums) {
            // Non unique  --> true
           if(!set.add(n)) {
            return true;
           }
        }
        return false;
    }
}