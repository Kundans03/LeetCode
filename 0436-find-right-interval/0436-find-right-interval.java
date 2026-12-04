class Solution {
    public int[] findRightInterval(int[][] intervals) {
        int[][] startList = new int[intervals.length][2]; // {start, index}
        int[] list = new int[intervals.length]; // {index}

        for (int i = 0; i < intervals.length; i++) {
            startList[i][0] = intervals[i][0];
            startList[i][1] = i;
        }

        Arrays.sort(startList, (a, b) -> Integer.compare(a[0], b[0]));

        for (int i = 0; i < intervals.length; i++) {
            int l = 0;
            int r = list.length - 1;
            int target = intervals[i][1];
            int bestIdx = -1;

            while (l <= r) {
                int mid = l + (r - l) / 2;

                if (startList[mid][0] >= target) {
                    r = mid - 1;
                    bestIdx = startList[mid][1];
                } else {
                    l = mid + 1;
                }
            }
            list[i] = bestIdx;
        }

        return list;
    }
}