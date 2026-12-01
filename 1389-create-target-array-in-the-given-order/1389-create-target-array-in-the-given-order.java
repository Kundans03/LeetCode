class Solution {
    public static void moveAside(int[] nums, int startIndex) {
        int s = startIndex + 1;
        int e = nums.length - 1;

        for (int i = e; i >= s; i--) {
            nums[i] = nums[i - 1];
        }
    }

    public int[] createTargetArray(int[] nums, int[] index) {
        int[] targetArr = new int[index.length];
        Arrays.fill(targetArr, -1);

        for (int i = 0; i < nums.length; i++) {
            if (targetArr[index[i]] != -1) {
                moveAside(targetArr, index[i]);
            }
            targetArr[index[i]] = nums[i];
        }

        return targetArr;
    }
}