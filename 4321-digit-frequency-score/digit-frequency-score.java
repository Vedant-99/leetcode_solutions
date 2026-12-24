class Solution {
    public int digitFrequencyScore(int n) {
        HashMap<Integer,Integer> map = new HashMap<>();
        while(n>0){
            map.put(n%10, map.getOrDefault(n%10,0)+1);
            n/=10;
        }
        int total =0;
        for(int digit:map.keySet()){
            total += map.get(digit)*digit;
        }
        return total;
        
    }
}