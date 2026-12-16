class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        if(strs == null || strs.length == 0) {
            return null ArrayList<>();
        }
        
        Map<String, list<String>> list = new HashMap<>();

        for(String s: strs) {
            char[] c = s.toCharArray();
            Array.sort(c);
            String key = new String(c);

            map.put(key, new ArrayList<>());
            map.get(key, new ArrayList<>());
        }
        return new ArrayList<>(map.values());
    }
}
