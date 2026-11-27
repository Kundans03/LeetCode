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

        Set<Integer> bobSet = new HashSet<>();

        for (int bobCandie : bobSizes) {
            bobSet.add(bobCandie);
        }

        for (int aliceCandie : aliceSizes) {
            int targetBobCandie = aliceCandie + diff;
            if (bobSet.contains(targetBobCandie)) {
                return new int[] { aliceCandie, targetBobCandie };
            }
        }
        
        return new int[] { -1, -1 };
    }
}