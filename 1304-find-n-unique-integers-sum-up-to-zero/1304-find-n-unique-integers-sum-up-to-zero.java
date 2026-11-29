class Solution {
    public int[] sumZero(int n) {
        boolean isEven = false;

        if (n % 2 == 0) {
            isEven = true;
        }

        int[] arr = new int[n];

        if (isEven) {
            for (int i = 0, j = 1, k=n-1; i < k; i++, j++, k--) {
                arr[i] = j;
                arr[k] = j * -1;
            }
        } else {
            for (int i = 0, j = 1, k = n - 1; i <= k; i++, j++, k--) {
                if (i == k) {
                    arr[i] = 0;
                    break;
                }
                arr[i] = j;
                arr[k] = j * -1;
            }
        }

        return arr;
    }
}