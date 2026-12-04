class Solution {
    public int[] findRightInterval(int[][] intervals) {
        int[] list = new int[intervals.length];

        for (int i = 0; i < intervals.length; i++) {
            list[i] = -1;
            int minStart = Integer.MAX_VALUE;
            int minStartIdx = -1;
            for (int j = 0; j < intervals.length; j++) {
                if (intervals[j][0] >= intervals[i][1]) {
                    minStart = Math.min(minStart, intervals[j][0]);
                    if (minStart == intervals[j][0]) {
                        minStartIdx = j;
                    }
                }
            }
            list[i] = minStartIdx;
        }

        return list;
    }
}