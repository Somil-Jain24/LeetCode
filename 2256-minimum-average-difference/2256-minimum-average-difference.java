
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;
        long sum = 0;

        for (int num : nums) {
            sum += num;
        }

        long leftSum = 0;
        long min = Long.MAX_VALUE;
        int idx = 0;

        for (int i = 0; i < n; i++) {

            leftSum += nums[i];
            long leftAvg = leftSum / (i + 1);

            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = (sum - leftSum) / (n - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < min) {
                min = diff;
                idx = i;
            }
        }

        return idx;
    }
}
