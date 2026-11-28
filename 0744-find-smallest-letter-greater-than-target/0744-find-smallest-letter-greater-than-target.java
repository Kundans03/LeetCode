class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int targetAscii = (int) target;

        for (char c : letters) {
            int cAscii = (int) c;

            if (cAscii - targetAscii > 0) {
                // System.out.println(c);
                return c;
            }
        }

        // System.out.println(letters[0]);
        return letters[0];
    }
}