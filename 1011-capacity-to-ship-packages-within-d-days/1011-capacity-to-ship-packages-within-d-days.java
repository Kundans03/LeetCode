class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int minCap = 0;
        int maxCap = 0;

        for (int weight : weights) {
            maxCap += weight;
            if (weight > minCap) {
                minCap = weight;
            }
        }

        int result = maxCap;

        while (minCap <= maxCap) {
            int midCap = minCap + (maxCap - minCap) / 2;

            int day = 1;
            int capicity = 0;

            for (int weight : weights) {
                if (day > days) {
                    break;
                }

                if (capicity + weight > midCap) {
                    day++;
                    capicity = 0;
                }

                capicity += weight;
            }

            if (day <= days) {
                maxCap = midCap - 1;
                result = midCap;
            } else {
                minCap = midCap + 1;
            }

        }

        return result;

    }
}