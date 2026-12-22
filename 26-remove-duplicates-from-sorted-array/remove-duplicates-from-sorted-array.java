class Solution {
    public int removeDuplicates(int[] nums) {
        int left = 0, right = 1;
        while(right<nums.length){
            if(nums[left]!=nums[right]) left++;
            nums[left] =nums[right];
            right++;
        }
        int k  = left+1;
        return k;
    }
}