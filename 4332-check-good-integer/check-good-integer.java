class Solution {
    public boolean checkGoodInteger(int n) {
        int digitsum = digitSum(n);
        int Sdigitsum = squareSum(n);
        if(Sdigitsum-digitsum >= 50) return true;
        return false;
    }
    public int digitSum(int n){
        int sum = 0;
        while(n>0){
            sum+=n%10;
            n/=10;
        }
        return sum;
    }
    public int squareSum(int n){
        int sum = 0;
        while(n>0){
            int ld =n%10;
            sum+= Math.pow(ld,2);
            n/=10;
        }
        return sum;
    }
}