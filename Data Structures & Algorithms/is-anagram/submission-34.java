class Solution {
    public boolean isAnagram(String s, String t) {

        for(int i = 0; i < s.length(); i ++) {
            for(char j = 0; j < t length(); j ++) {
                if(s.chartAt(i) == t.charAt(j)) {
                    return true;
                }
            }
            return false;
        }

    }
}
