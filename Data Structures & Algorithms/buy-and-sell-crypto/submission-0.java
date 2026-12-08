class Solution {
    public int maxProfit(int[] prices) {
        int maxprofit=0;
        for(int i=0;i<prices.length-1;i++){
            for(int j=i+1;j<prices.length;j++){
                maxprofit=Math.max(maxprofit,prices[j]-prices[i]);
            }
        }
        if(maxprofit>0){
            return maxprofit;
        }
        return 0;
    }
}
