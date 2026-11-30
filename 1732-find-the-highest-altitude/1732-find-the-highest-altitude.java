class Solution {
    public int largestAltitude(int[] gain) {
        int highestAltitude = 0;
        int currentAltitude = 0;

        for (int alt : gain) {
            currentAltitude += alt;
            if (currentAltitude > highestAltitude) {
                highestAltitude = currentAltitude;
            }
        }

        return highestAltitude;
    }
}