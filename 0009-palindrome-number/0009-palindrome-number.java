class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        String num = Integer.toString(x);

        for (int l = 0, r = num.length() - 1; l <= r; l++, r--) {
            if (num.charAt(l) != num.charAt(r)) {
                return false;
            }
        }

        return true;
    }
}