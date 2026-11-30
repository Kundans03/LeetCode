class Solution {
    public boolean checkIfPangram(String sentence) {
        int[] lettersArr = new int[26];

        for (int i = 0; i < sentence.length(); i++) {
            int positionInArr = sentence.charAt(i) - 'a'; // a = 97
            lettersArr[positionInArr] = 1;
        }

        for (int e : lettersArr) {
            if (e == 0) {
                return false;
            }
        }

        return true;
    }
}