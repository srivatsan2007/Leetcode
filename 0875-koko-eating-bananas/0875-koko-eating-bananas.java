
class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int low = 1;
        int high = 0;

        // Find the maximum pile
        for (int pile : piles) {
            high = Math.max(high, pile);
        }

        // Binary Search
        while (low <= high) {

            int mid = low + (high - low) / 2;

            long totalHours = 0;

            // Calculate total hours
            for (int pile : piles) {

                totalHours += (pile + (long) mid - 1) / mid;
            }

            if (totalHours <= h) {
                high = mid - 1;
            } 
            else {
                low = mid + 1;
            }
        }

        return low;
    }
}
