class Solution {
    public int lengthOfLastWord(String s) {
        int wordLength = 0;

        for (int i = s.length() - 1; i >= 0; i--) {
            if (wordLength > 0 && s.charAt(i) == 32) {
                return wordLength;
            } else if (s.charAt(i) != 32) {
                wordLength++;
            }
        }

        return wordLength;
    }
}