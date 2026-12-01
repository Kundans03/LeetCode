class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder commonPrefix = new StringBuilder();
        int commomPrefixLength = strs[0].length();

        for (int i = 1; i < strs.length; i++) {
            int prefix = 0;

            for (int l = 0; l < Math.min(strs[i - 1].length(), strs[i].length()); l++) {
                if (strs[i - 1].charAt(l) != strs[i].charAt(l)) {
                    break;
                } else {
                    prefix++;
                }
            }

            commomPrefixLength = Math.min(commomPrefixLength, prefix);
        }

        for (int i = 0; i < commomPrefixLength; i++) {
            commonPrefix.append(strs[0].charAt(i));
        }

        return commonPrefix.toString();
    }
}