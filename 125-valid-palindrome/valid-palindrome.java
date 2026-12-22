class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        StringBuilder str = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(isChar(c))str.append(c);
        }
        int st = 0;
        int e = str.length()-1;
        while(st<=e){
            if(str.charAt(st)!=str.charAt(e)) return false;
            else{
                st++;
                e--;
            }
        }
        return true;

    }
    public boolean isChar(char c){
        if((c>='A'&& c <='Z')||(c>='a' && c <='z')||(c>='0' && c<='9')) return true;
        return false;
    }
}