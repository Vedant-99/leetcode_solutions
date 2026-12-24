class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        int count =0;
        for(int num:nums){
            int ld = 0;
            while(num>0){
                ld = num%10;
                if(ld%10==digit) count++;
                num /=10;
            }
        }
        return count;
    }
}