class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        if(strs == null || strs.length == 0) {
            return new ArrayList<>();
        }
        
        Map<String, List<String>> list = new HashMap<>();

        for(String s: strs) {
            char[] c = s.toCharArray();
            Arrays.sort(c);
            String key = new String(c);

            Map.put(key, new ArrayList<>());
            Map.get(key, new ArrayList<>());
        }
        return new ArrayList<>(Map.values());
    }
}
