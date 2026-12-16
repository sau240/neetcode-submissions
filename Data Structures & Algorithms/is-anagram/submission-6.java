class Solution {
    public Boolean isAnagram(String s, String t) {
        if (s.length() == 0 || t.length() == 0) {
            return false;
        }
        int m = s.length();
        int n = t.length();
        for (int i = 0; i < m; i++) {
            for (int j = i + 1; j < n; j++) {
                if (m == n) {
                    return true;
                }
            }
        }
        return false;
    }
}
