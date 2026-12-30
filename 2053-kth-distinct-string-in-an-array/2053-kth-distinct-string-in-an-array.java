class Solution {
    public String kthDistinct(String[] arr, int k) {

        Map<String, Integer> map = new HashMap<>();

        for (String str : arr) {
            map.put(str, map.getOrDefault(str, 0) + 1);
        }

        int c = 0;

        for (String str : arr) {

            if (map.get(str) == 1) {
                c++;

                if (c == k) {
                    return str;
                }
            }
        }

        return "";
    }
}