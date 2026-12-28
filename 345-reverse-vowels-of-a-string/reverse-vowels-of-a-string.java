class Solution {
    public String reverseVowels(String s) {
        int i=0,j=s.length()-1;
        StringBuilder str = new StringBuilder(s);
        while(i<j){
            if(!isVowel(str.charAt(i))) i++;
            else if(!isVowel(str.charAt(j))) j--;
            else {
                char temp = str.charAt(i);
                str.setCharAt(i,str.charAt(j));
                str.setCharAt(j,temp);
                i++;
                j--;
            }
        }
        return str.toString();
    }
    public boolean isVowel(char ch){
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') return true;
        return false;
    }
}