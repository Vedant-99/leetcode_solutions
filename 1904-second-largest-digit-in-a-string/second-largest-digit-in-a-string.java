class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> set = new TreeSet<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(isNum(ch)){
                set.add(ch-'0');
            }
        }
        if(set.size()<2) return -1;
        int[] ans = new int[set.size()];
        int i=0;
        for(int n:set){
            ans[i++] = n;
        }
        return ans[ans.length-2];
    }
    public boolean isNum(char ch){
        if(ch>='0' && ch<='9') return true;
        return false;
    }
}