class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = nums1.length;
        for (; i > 0 && n > 0; i--) {
            if (m > 0 && nums1[m - 1] >= nums2[n - 1]) {
                int temp = nums1[i - 1];
                nums1[i - 1] = nums1[m - 1];
                nums1[m - 1] = temp;
                m--;
            } else {
                nums1[i - 1] = nums2[n - 1];
                n--;
            }
        }

        for (; i > 0; i--) {
            int temp = nums1[i - 1];
            nums1[i - 1] = nums1[m - 1];
            nums1[m - 1] = temp;
            m--;
        }
    }
}