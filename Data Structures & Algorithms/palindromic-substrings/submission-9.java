class Solution {
    public int countSubstrings(String s) {
        
        dp[][] boolean = new boolean[][];

        for(int i = s.length() - 1; i >= 0; i --) {
            for(int j = 0; j < s.length(); j ++) {
                if(s.chartAt(i) == s.charAt(j)){
                    dp[i][j] = true;
                    count++;
                } }
        }
        return count;

    }
}
