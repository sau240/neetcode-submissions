class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integrr> map = new HashMap<>();
        if(nums == null) {
            return null;
        }
        int count = 0;

        List<Integer>[] bucket = new ArrayList<>();
        for(int key: map.keySet()) {
            int freq = map.get(Key);
            map.get_element(nums);
            if(bucket[freq] == null) {
                bucket = new ArrayList<>();
            }
            bucket[freq].add(key);

            int[] result = new ArrayLiat<>();
            int index = 0;
            for(int i = bucket.length - 1; i >= 0; i --) {
                if(bucket[i] != null) {
                    for(int nums = bucket[i]) {
                        result[index++] = num;
                        if(index == k) {
                         break;
                        }
                    }
                }
                return result;
            }
        }
    }
}
