class Solution {
    public String replaceDigits(String s) {
        StringBuilder str = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            if (i % 2 == 0) {
                str.append(s.charAt(i));
            } 
            else {
                char ch = s.charAt(i - 1);
                int num = s.charAt(i) - '0';

                str.append((char)(ch + num));
            }
        }

        return str.toString();
    }
}