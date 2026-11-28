class Solution {
    public int findKthPositive(int[] arr, int k) {
        int[] numList = new int[2001];

        for (int num : arr) {
            numList[num] = 1;
        }

        for (int i = 1; i < numList.length; i++) {
            if (numList[i] != 1) {
                k--;
            }
            if (k == 0) {
                return i;
            }
        }

        return -1;
    }
}