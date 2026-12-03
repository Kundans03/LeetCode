class Solution {
    public int findDuplicate(int[] nums) {
        int[] set = new int[nums.length + 1];

        for (int i = 0; i < nums.length; i++) {
            set[nums[i]]++;
        }

        for (int i = 0; i < set.length; i++) {
            if (set[i] > 1) {
                return i;
            }
        }

        return -1;
    }
}