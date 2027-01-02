class Solution {
    List<String> ans = new ArrayList<>(); 
    public List<String> generateParenthesis(int n) {
        Generate(n,0,0,"");
        return ans;
    }
    public void Generate(int n,int open, int close, String s){
        if(s.length() == 2*n){
            ans.add(s);
            return;
        }
        if(open<n) Generate(n,open+1,close,s+'(');
        if(close<open) Generate(n,open,close+1,s+')');

    }
}