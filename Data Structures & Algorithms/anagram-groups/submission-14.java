class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        if(strs == null) {
            return null;
        }
        for(String s: strs) {
            int[] substring = s.toCharArray();
            Arrays.sort(substring);

            String key = new String(chars);

            if(map.contains(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get((key).add(s));
        }
        return new ArrayList<>(map.values());
    }
}
