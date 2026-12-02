class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        String num = Integer.toString(x);
        String reversed = new StringBuilder(num).reverse().toString();

        return num.equals(reversed);
    }
}