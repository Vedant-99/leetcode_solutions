class Solution {
    public boolean validDigit(int n, int x) {
        int num = n;
        if(firstDigit(num)==x) return false;
        while(num>0){
            if(num%10==x) return true;
            num/=10;
        }
        return false;
    }
    public int firstDigit(int n){
        while(n>=10){
            n/=10;
        }
        return n;
    }
}