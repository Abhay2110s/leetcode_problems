class Solution {
    public long maxProduct(int[] nums) {
        long first = 0;
        long second = 0;
        for (int e : nums) {
            long current = Math.abs((long) e);
            if (current > first) {
                second = first;
                first = current;
            } else if (current > second) {
                second = current;
            }
        }
        return first * second * 100000L;
    }
}