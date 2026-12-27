class Solution {
    public String removeDuplicates(String s, int k) {
        Stack<Character> charStk = new Stack<>();
        Stack<Integer> countStk = new Stack<>();
        
        for (char ch : s.toCharArray()) {
            if (!charStk.isEmpty() && charStk.peek() == ch) {
                countStk.push(countStk.pop() + 1); 
            } else {
                charStk.push(ch);
                countStk.push(1);
            }
            
 
            if (countStk.peek() == k) {
                charStk.pop();
                countStk.pop();
            }
        }
        
        StringBuilder sb = new StringBuilder();
        while (!charStk.isEmpty()) {
            char ch = charStk.pop();
            int count = countStk.pop();
            for (int i = 0; i < count; i++) {
                sb.append(ch);
            }
        }
        
        return sb.reverse().toString();
    }
}
