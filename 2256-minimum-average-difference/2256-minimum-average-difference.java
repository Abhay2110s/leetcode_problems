
class Solution {
    public int minimumAverageDifference(int[] nums) {

        long minavg = Long.MAX_VALUE;
        long sum1 = 0;
        long sum2 = 0;

        int n = nums.length;
        int ans = 0;
        for (int num : nums) {
            sum2 += num;
        }

        for (int i = 0; i < n; i++) {
            sum1 += nums[i];
            sum2 -= nums[i];
            long avg1 = sum1 / (i + 1);
            long avg2 = (i == n - 1) ? 0 : sum2 / (n - i - 1);

            long avg = Math.abs(avg1 - avg2);

            if (avg < minavg) {
                minavg = avg;
                ans = i;
            }
        }

        return ans;
    }
}
