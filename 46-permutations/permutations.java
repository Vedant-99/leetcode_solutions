class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        helper(nums,0,res);
        return res;
    }
    public void helper(int[] nums, int idx, List<List<Integer>> res){
        if(idx == nums.length){
            List<Integer> a = new ArrayList<>();
            for(int i=0;i<nums.length;i++){
                a.add(nums[i]);
            }
            res.add(a);
            return;
        }
        for(int j=idx;j<nums.length;j++){
            swap(nums,idx,j);
            helper(nums,idx+1,res);
            swap(nums,idx,j);
        }

    }
    public void swap(int[] nums, int i, int j){
        int t = nums[i];
        nums[i] = nums[j];
        nums[j] = t;
    }
}