class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(char ch : s.toCharArray()) {
            if(ch >= '0' && ch <= '9') {
                int n = ch - '0';

                if(!arr.contains(n)) {
                    arr.add(n);
                }
            }
        }
        Collections.sort(arr);
        return arr.size() < 2 ? -1 : arr.get(arr.size() - 2);
    }
}