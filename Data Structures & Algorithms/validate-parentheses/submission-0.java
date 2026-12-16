class Solution {
    public boolean isValid(String s) {
        Stack<Character> stk = new Stack<>();


        for(int i = 0; i < s.length; i ++){
            char c = s.charAt(i);
            if(i == "(") {
                stk.push(")");
            } else if(i == "[") {
                stk.push("]");
            }else if(i == "{") {
                stk.push("}");
            } else {
               if(stk.isEmpty() || stk.pop) {
                    return null;
                }
            }
        }
        return stk.isEmpty();
    }
}
