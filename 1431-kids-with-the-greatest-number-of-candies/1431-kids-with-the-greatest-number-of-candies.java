class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int heighestCandies = -1;
        ArrayList<Boolean> resultList = new ArrayList<Boolean>();

        for (int candie : candies) {
            heighestCandies = Math.max(heighestCandies, candie);
        }

        for (int candie : candies) {
            resultList.add(candie + extraCandies >= heighestCandies);
        }

        return resultList;
    }
}