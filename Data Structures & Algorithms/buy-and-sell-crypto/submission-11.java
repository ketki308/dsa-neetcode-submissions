class Solution {
    public int maxProfit(int[] prices) {
        int maxcount=0;
        int num=prices[0];
        for(int i=1;i<prices.length;i++){
            num=Math.min(num,prices[i]);
            maxcount=Math.max(maxcount,prices[i]-num);
        }
        return maxcount;
    }
}
