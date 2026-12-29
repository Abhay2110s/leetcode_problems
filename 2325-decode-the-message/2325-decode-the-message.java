class Solution {
    public String decodeMessage(String key, String message) {
        Map<Character, Character> map = new HashMap<>();

        char val = 'a';
        for (char ch : key.toCharArray()) {
            if (ch != ' ' && !map.containsKey(ch)) {
                map.put(ch, val);
                val++;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (char ch : message.toCharArray()) {
            if (ch != ' ') {
                sb.append(map.get(ch));
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}
