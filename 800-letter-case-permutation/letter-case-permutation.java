class Solution {
    List<String> ans= new ArrayList<>();
    public List<String> letterCasePermutation(String s) {
        generate(0,s,"");
        return ans;
    }
    public void generate(int idx,String s,String temp){
        if(idx == s.length()){
            ans.add(temp);
            return;
        }
        char ch = s.charAt(idx);
        if(isChar(ch)){
            generate(idx+1,s,temp+Character.toLowerCase(ch));
            generate(idx+1,s,temp+Character.toUpperCase(ch));
        }
        else{
            generate(idx+1,s,temp+ch);
        }

    }
    public boolean isChar(char ch){
        if(ch>='A' && ch<='Z' || ch>='a' && ch<='z') return true;
        return false;
    }
}