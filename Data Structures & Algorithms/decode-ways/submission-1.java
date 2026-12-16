class Solution {
    public int numDecodings(String s) {
        HashMap<Integer, character> map = new HashMap<>();
        if (s == null || s.length() == 0) {
            return 0;
        }
        int n = s.length();
        int[] dp = new int[i + 1];
        dp[0] = 0;
        dp[1] = 0;

        for (int i = 2; i <= n; i++) {
            int digitO = Integer parseInt(s.substring(i - 1, i));
            int digitT = Integer parseInt(a.substring(i - 2, i));
        }

        if (digitO >= 1 && digitO <= 9) {
            dp[i] = dp[i - 1];
        }
        if (digitT >= 10 && digitT <= 26) {
            dp[i] = dp[i - 2];
        }
    }
    return dp[n];
}
}
