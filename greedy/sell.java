class sell {
    public int maxProfit(int[] prices) {
        int price=0;
        int buy=prices[0];
        for(int i=1;i<prices.length;i++){
            if(buy>prices[i]){
                buy=prices[i];
            }
            price=Math.max(price,prices[i]-buy);
        }
        return price;
    }
}

///for maximum of sell stcok
//  int profit=0;

//        for(int i=1;i<prices.length;i++){
//          if(prices[i]>prices[i-1]){
//             profit+=prices[i]-prices[i-1];
//          }
//        } 
//        return profit;
// Input: prices = [7,1,5,3,6,4]
// Output: 5        // Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
