class Solution {
    public Boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int m = s.length();
        int n = t.length();
        for (int i = 0; i < m; i++) {
            for (int j = i + 1; j < n; j++) {
                if (m.charAt(i) == n.charAt(j)) {
                    return true;
                }
            }
        }
        return false;
    }
}
