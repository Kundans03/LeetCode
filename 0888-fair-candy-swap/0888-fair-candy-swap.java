class Solution {
    public int candieSum(int[] arr) {
        int totalCandies = 0;
        for (int candie : arr) {
            totalCandies += candie;
        }
        return totalCandies;
    }

    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int aliceCandies = candieSum(aliceSizes);
        int bobCandies = candieSum(bobSizes);

        int diff = (bobCandies - aliceCandies) / 2;

        for (int aliceCandie : aliceSizes) {
            int a = aliceCandie + diff;
            for (int bobCandie : bobSizes) {
                if (bobCandie == a) {
                    return new int[] { aliceCandie, a };
                }
            }
        }
        return new int[] { -1, -1 };
    }
}