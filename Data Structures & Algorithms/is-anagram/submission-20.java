class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() == 0 || t.length() == 0) {
            return false;
        }

        for(char st = 0; st <= s.length() - 1; st ++) {
            for(char tt = t.length() - 1; tt >= t.length(); tt --) {
                if(string[st] == string[tt]) {
                    return true;
                } else {
                    return false;
                }
            }
        }
        return false;
    }
}
