class Solution {
    public boolean isEven(int num){
        int digitCount = 0;

        while(num > 0){
            digitCount++;
            num /= 10;
        }
        return digitCount % 2 == 0;
    }
    public int findNumbers(int[] nums) {
        int EvenCount = 0;

        for(int num:nums){
            if(isEven(num)){
                EvenCount++;
            }
        }

        return EvenCount;
    }
}