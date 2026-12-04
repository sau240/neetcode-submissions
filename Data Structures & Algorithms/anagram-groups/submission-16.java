class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        if(strs == null) {
            return null;
        }
        for(String s: strs) {
            char[] substring = s.toCharArray();
            Arrays.sort(substring);

            String key = new String(substring);

            if(!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
