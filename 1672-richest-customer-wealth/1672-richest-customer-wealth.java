class Solution {
    public int maximumWealth(int[][] accounts) {
        int biggestWealth = 0;

        for (int[] bank : accounts) {
            int wealth = 0;
            for (int balance : bank) {
                wealth += balance;
            }
            biggestWealth = Math.max(biggestWealth, wealth);
        }
        return biggestWealth;
    }
}