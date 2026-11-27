class Solution {
    public int searchNum(int[] arr, int num, boolean fromBack) {
        if (fromBack) {
            for (int i = arr.length - 1; i >= 0; i--) {
                if (arr[i] == num) {
                    return i;
                }
            }
        } else {
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == num) {
                    return i;
                }
            }
        }
        return -1;
    }

    public int[] twoSum(int[] nums, int target) {
        int[] copy = nums.clone();
        Arrays.sort(nums);

        int first = 0;
        int last = nums.length - 1;

        int[] result = new int[] { -1, -1 };

        while (result[0] < 0) {
            if (nums[first] + nums[last] > target) {
                last--;
            } else if (nums[first] + nums[last] < target) {
                first++;
            } else {
                result[0] = searchNum(copy, nums[first], false);
                result[1] = searchNum(copy, nums[last], true);
            }
        }

        return result;
    }
}