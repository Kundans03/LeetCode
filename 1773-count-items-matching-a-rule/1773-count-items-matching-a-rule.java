class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int itemsSatisfyingConditions = 0;

        int key = 2;

        if (ruleKey.equals("type")) {
            key = 0;
        } else if (ruleKey.equals("color")) {
            key = 1;
        }

        for (List<String> item : items) {
            if (item.get(key).equals(ruleValue)) {
                itemsSatisfyingConditions++;
            }
        }

        return itemsSatisfyingConditions;
    }
}