class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        String num = Integer.toString(x);
        StringBuilder Nnum = new StringBuilder();

        for (int r = num.length() - 1; r >= 0; r--) {
            Nnum.append(num.charAt(r));
        }

        return Nnum.toString().equals(num);
    }
}