class Solution {
    public int minOperations(int[] nums) {
        int e =0, o =1;
        int noOfOp =0;
        while(e<nums.length || o<nums.length){
            if(e<nums.length){
                if(isPrime(nums[e])) e+=2;
                else{
                    nums[e]=nums[e]+1;
                    noOfOp++;
                }
            }
            if(o<nums.length){
                if(isPrime(nums[o])){
                    nums[o]+=1;
                    noOfOp++;
                }
                else o+=2;
            }
        }
        return noOfOp;
    }
    public boolean isPrime(int n){
        if(n<=1) return false;
        for(int i=2;i*i<=n;i++){
            if(n%i==0) return false;
        }
        return true;
    }
}