class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int num1 = m - 1;
        int num2 = n - 1;

        int i = nums1.length - 1;

        for (; i >= 0 && num2 >= 0 && num1 >= 0; i--) {
            if (nums1[num1] > nums2[num2]) {
                nums1[i] = nums1[num1--];
            } else {
                nums1[i] = nums2[num2--];
            }
        }

        for (; num1 >= 0 || num2 >= 0; i--) {
            if (num1 >= 0) {
                nums1[i] = nums1[num1--];
            } else {
                nums1[i] = nums2[num2--];
            }
        }

    }
}