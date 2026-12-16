class Solution {
    public int[] twoSum(int[] numbers, int target) {

        List<Integer> count = new ArrayList<>();
        if(numbers == null) {
            return null;
        }

        for(int i = 0; i < numbers.length; i ++) {
            if(numbers[i] < target) {
                count.add(numbers[i]);
            }
        }
        return count;
        
    }
}
