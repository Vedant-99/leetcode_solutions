class Solution {
    public boolean isPalindromic(String s) {
        StringBuilder sb = new StringBuilder(s.length()*8);
        for(char ch : s.toCharArray()){
            String str = Integer.toBinaryString(ch);
            for(int i=str.length();i<8;i++){
                sb.append("0");
            }
            sb.append(str);
        }
        int left = 0, right = sb.length()-1;
        while(left<right){
            if(sb.charAt(left)!=sb.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
}