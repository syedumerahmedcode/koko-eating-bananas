public class Solution {

    public static int minEatingSpeed(int[] piles, int h) {
        /**
         * initializing variables
         */
        int left = 1, right = 1;
        /**
         * for the right pointer, we find the maximum value inside the given piles
         */
        for (int pile : piles) {
            right = Math.max(right, pile);
        }
        /**
         * Applying binary search
         */
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (canFinish(piles, mid, h)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    /**
     * Helper method to calculate when bananas can finished eating.
     * 
     * @param piles The number of bananas in the pile
     * @param speed The spped of eating the current pile
     * @param h     the hour value
     * @return
     */
    private static boolean canFinish(int[] piles, int speed, int h) {
        int hours = 0;
        /**
         * calculate how many hour it will take to complete the pile
         */
        for (int pile : piles) {
            /**
             * The the speed is smaller than pile, then we need more hours. Else we finish
             * it it in 1 hour.
             */
            hours += Math.ceil((double) pile / speed);
        }
        /**
         * If the number of hours is <= h, then that speed can finish all the bananas.
         */
        return hours <= h;
    }

}
