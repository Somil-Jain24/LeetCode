
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] leftLen = new int[n];
        int[] rightLen = new int[n];

        int[] leftDiff = new int[n];
        int[] rightDiff = new int[n];

        // Longest arithmetic subarray ending at i
        leftLen[0] = 1;

        for (int i = 1; i < n; i++) {
            int diff = nums[i] - nums[i - 1];

            if (i > 1 && leftDiff[i - 1] == diff) {
                leftLen[i] = leftLen[i - 1] + 1;
            } else {
                leftLen[i] = 2;
            }

            leftDiff[i] = diff;
        }

        // Longest arithmetic subarray starting at i
        rightLen[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            int diff = nums[i + 1] - nums[i];

            if (i < n - 2 && rightDiff[i + 1] == diff) {
                rightLen[i] = rightLen[i + 1] + 1;
            } else {
                rightLen[i] = 2;
            }

            rightDiff[i] = diff;
        }

        // Find the longest arithmetic subarray without modification
        int ans = 1;

        for (int len : leftLen) {
            ans = Math.max(ans, len);
        }

        if (ans == n) return n;

        // We can always extend an existing arithmetic subarray by 1
        ans++;

        // Try changing every interior element
        for (int i = 1; i < n - 1; i++) {

            int diff = nums[i + 1] - nums[i - 1];

            // Middle element must be an integer
            if (diff % 2 != 0) continue;

            diff /= 2;

            // Extend the left arithmetic subarray
            if (leftDiff[i - 1] == diff) {
                ans = Math.max(ans, leftLen[i - 1] + 2);
            }

            // Extend the right arithmetic subarray
            if (rightDiff[i + 1] == diff) {
                ans = Math.max(ans, rightLen[i + 1] + 2);
            }

            // Join both left and right arithmetic subarrays
            if (leftDiff[i - 1] == diff &&
                rightDiff[i + 1] == diff) {

                ans = Math.max(ans,
                    leftLen[i - 1] + rightLen[i + 1] + 1);
            }
        }

        return ans;
    }
}
