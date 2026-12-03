class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int minSpeed = 1;
        int maxSpeed = 0;

        for (int pile : piles) {
            maxSpeed = Math.max(maxSpeed, pile);
        }

        while (minSpeed <= maxSpeed) {
            int mid = minSpeed + (maxSpeed - minSpeed) / 2;

            long usedHours = 0;

            for (int pile : piles) {
                if (usedHours > h) {
                    break;
                }
                int hNeeded = (int) Math.ceil((double) pile / mid);
                usedHours += hNeeded;
            }

            if (usedHours <= h) {
                maxSpeed = mid - 1;
            } else {
                minSpeed = mid + 1;
            }
        }

        return minSpeed;

    }

}