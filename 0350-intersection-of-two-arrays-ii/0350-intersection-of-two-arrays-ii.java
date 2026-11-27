class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int[] numCount = new int[1001];
        // Arrays.fill(numCount, -1);

        for (int num : nums1) {
            numCount[num]++;
        }

        ArrayList<Integer> Arr = new ArrayList<>();

        for (int num : nums2) {
            if (numCount[num] > 0) {
                Arr.add(num);
                numCount[num]--;
            }
        }

        int[] result = new int[Arr.size()];

        for (int i = 0; i < Arr.size(); i++) {
            result[i] = Arr.get(i);
        }

        return result;

    }
}