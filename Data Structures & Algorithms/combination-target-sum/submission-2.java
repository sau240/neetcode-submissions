class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {

        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, target, 0, new ArrayList<>(), result);
        return result;
    }
        
        private void backtrack(int[] nums, int target, int sum, int start, int end, List<Integer> current, List<List<Integer>> result) {
            if(sum == 0) {
                return new ArrayList<>(sum);
                return;
            }
            if(sum < 0) {
                return;
            }
            for(int i = start; i < nums.length; i ++) {
                current.add(nums[i]);
                backtrack(nums, sum - nums[i], i, current, result);
                current.remove(current.size() - 1);
            }
        }
    }