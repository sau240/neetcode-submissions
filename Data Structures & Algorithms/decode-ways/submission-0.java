class Solution {
    public int numDecodings(String s) {
        HashMap <Integer, character > map = new HashMap<>();
        if(s.length() == 0 || s == null) {
            return 0;
        }
        char s = new int[26]{};
        dp[0] = 0;
        dp[1] = 0;

        for(int v: s) {
            map.add(Integer, s);
        }
        return map;
    }
}
