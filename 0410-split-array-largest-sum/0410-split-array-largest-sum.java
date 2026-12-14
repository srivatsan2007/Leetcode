
class Solution {
    public int splitArray(int[] nums, int k) {

        int low = 0;
        int high = 0;

        // Find minimum and maximum possible answers
        for (int num : nums) {
            low = Math.max(low, num);
            high += num;
        }

        // Binary Search
        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (canSplit(nums, k, mid)) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    // Check whether we can split the array
    public boolean canSplit(int[] nums, int k, int maxSum) {

        int parts = 1;
        int sum = 0;

        for (int num : nums) {

            if (sum + num <= maxSum) {
                sum += num;
            } else {
                parts++;
                sum = num;
            }
        }

        return parts <= k;
    }
}
