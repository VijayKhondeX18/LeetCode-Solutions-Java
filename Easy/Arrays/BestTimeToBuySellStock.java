public class BestTimeToBuySellStock {
   public int maxProfit(int[] prices) {
        int buyprice=Integer.MAX_VALUE ;
        int maxprofit=0 ;
        int profit=0 ;

        for (int i=0 ;i<prices.length ;i++){
            if (buyprice <prices[i]){
                profit=prices[i]-buyprice ;
                maxprofit=Math.max(profit ,maxprofit) ;
            }
            else{
                buyprice=prices[i] ;
            }
        }
        return  maxprofit ;
    }
}
