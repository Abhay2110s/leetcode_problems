class Solution {
    public String resultingString(String s) {
         Stack<Character> stk = new Stack<>();
        
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            
            if (stk.isEmpty()) {
                stk.push(curr);
            } else {
                int diff = Math.abs(stk.peek() - curr);
                if (diff == 1 || diff == 25) {
                    stk.pop();
                } else {
                    stk.push(curr);
                }
            }
        }
        
        StringBuilder sb = new StringBuilder();
        for (char c : stk) {
            sb.append(c);
        }
        
        return sb.toString();
    }
}

