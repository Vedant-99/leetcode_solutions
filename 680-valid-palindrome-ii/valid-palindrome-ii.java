class Solution {
    public boolean validPalindrome(String s) {
        // StringBuilder str = new StringBuilder();
        int start = 0, end = s.length()-1;
        while(start<end){
            if(s.charAt(start)==s.charAt(end)){
                start++;
                end--;
            }
            else{
            return isPal(s,start+1,end)||isPal(s,start,end-1);
            }
        }
        return true;
    }
    public boolean isPal(String s, int st, int e){
        while(st<e){
            if(s.charAt(st)!=s.charAt(e)) return false;
            else{
                st++;
                e--;
            }

        }
        return true;
    }
}