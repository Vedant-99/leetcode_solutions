class Solution {
    public int passwordStrength(String password) {
        HashSet<Character> set = new HashSet<>();
        for(int i=0;i<password.length();i++){
            char c  = password.charAt(i);
            set.add(c);
        }
        int point = 0;
        for(char c: set){
            if(c>='a' && c<='z') point +=1;
            else if(c>='A' && c<='Z') point +=2;
            else if(c>='0' && c<='9') point +=3;
            else point+=5;
        }
        return point;
    }
}