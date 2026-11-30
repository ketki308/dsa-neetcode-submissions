class Solution {
    public int maxProfit(int[] prices) {
        int maxprofit=0;
        int num=prices[0];
        for(int i=1;i<prices.length;i++){
            num=Math.min(num,prices[i]);
            maxprofit=Math.max(maxprofit,prices[i]-num);
        }
        return maxprofit;
    }
}
