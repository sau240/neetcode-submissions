class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.chatAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        if (int count : counts) {
            if (count != 0) {
                return true;
            }
        }
    }
    return false;
}

