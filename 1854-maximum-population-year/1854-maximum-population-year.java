class Solution {
    public int maximumPopulation(int[][] logs) {
        int[] popYear = new int[101];

        // for (int i = 0; i < logs.length; i++) {
        //     for (int j = logs[i][0] - 2050 + 100; j < logs[i][1] - 2050 + 100; j++) {
        //         popYear[j]++;
        //     }
        // }

        for (int[] log : logs) {
            popYear[log[0] - 1950]++;
            popYear[log[1] - 1950]--;
        }

        for (int i = 1; i < popYear.length; i++) {
            popYear[i] += popYear[i - 1];
        }

        int maxPopulation = -1;
        int maxPopYear = -1;

        for (int k = 0; k < popYear.length; k++) {
            if (popYear[k] > maxPopulation) {
                maxPopYear = k;
                maxPopulation = popYear[k];
            }
        }

        return maxPopYear + 1950;

        // System.out.println(maxPopYear+1950);
    }
}