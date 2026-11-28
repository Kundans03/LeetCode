class Solution {
    public boolean checkIfExist(int[] arr) {
        int i = 0;

        while (i < arr.length - 1) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == 2 * arr[j] || arr[j] == 2 * arr[i]) {
                    return true;
                }
            }
            i++;
        }

        return false;
    }
}