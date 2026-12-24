class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        StringBuilder str = new StringBuilder();
        for(int i=0;i<nums.length;i++){
            str.append(nums[i]);
        }
        int c = 0;
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch-'0'==digit) c++; 
        }
        return c;
    }
}