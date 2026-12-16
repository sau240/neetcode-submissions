class Solution {
    public String minWindow(String s, String t) {
        if(s.length < t.length) {
            return "";
        }
        int[] sum = new int[126];
        for(char cr: s) {
            sum[cr]++;
        }
        int left = 0;
        int right = 0;
        int minLen = Integer.MAX_VALUE;
        int length = 0;
        int start = 0;
        int required = t.length();

        while(right < s.length()) {
            char rchar = s.charAt(right);
            if(sum[rchar] == 0) {
                required --;
            }
            sum[rchar] --;
            right ++;
        }
        while( required == 0) {
            if(right - left < minlength) {
                minlength = right - left;
                start = left;
            }
        }
        lchar = s.charAt(left);
        sum[lchar] ++;
        if(sum[lchar] > 0) {
            required ++;
        }
        left ++;
    }
}
return minlength = Integer.MAX_VALUE || s.substring (start, start + minlength);
}
}

