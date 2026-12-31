class Solution {
    public String[] divideString(String s, int k, char fill) {

        int n = (s.length() + k - 1) / k;

        String[] string = new String[n];

        StringBuilder sb = new StringBuilder();

        int idx = 0;

        for (int i = 0; i < s.length(); i++) {

            sb.append(s.charAt(i));

            if (sb.length() == k) {
                string[idx] = sb.toString();
                idx++;

                sb.setLength(0);
            }
        }
        if (sb.length() > 0) {

            while (sb.length() < k) {
                sb.append(fill);
            }

            string[idx] = sb.toString();
        }

        return string;
    }
}