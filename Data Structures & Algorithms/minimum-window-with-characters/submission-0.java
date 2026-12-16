class Solution {
    public String minWindow(String s, String t) {

        int[] length = new int[126];

        for(String str: string) {
            length[str]++;
        }
        int left =0;
        int right = 0;
        int window = Integer.MAX_VALUE;
        int required = t.length();
        int start = 0;
        
        while(right < s.length()) {
            char rchar = s.charAt(right);
            if(need(rChar) > 0) {
                required--;
            }
            need[rChar] --;
            right ++;
        while(right == 0) {
            if(right - left < minlen) {
                minlen = right - left;
                start = left;
            }
        }
        char lchar = s.charAt(right);
        need[lChar] ++;
        if(need[lChar] > 0) { 
            required ++;
        }
        left ++;
        }
    }
return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);}
