class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int[] countArr = new int[1001];
        for (int num : nums1) {
            countArr[num] = 1;
        }

        ArrayList<Integer> list = new ArrayList<>();

        for (int num : nums2) {
            if (countArr[num] == 1) {
                list.add(num);
                countArr[num]--;
            }
        }

        int[] resultArr = new int[list.size()];

        for (int i = 0; i < list.size(); i++) {
            resultArr[i] = list.get(i);
        }

        return resultArr;

    }
}