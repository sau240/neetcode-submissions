class Solution {
    public int maxProfit(int[] prices) {
        // n <= 100 // n <= 200
        // Binary, Mathematical computation, bitwise
        int left = 0;
        int right = prices.length() - 1;
        for(int price: prices) {
            if(price < minPrice) {
                minPrice = Price;
            }
            else if(price - minPrice > maxProfit) {
                maxProfit = price - minPrice;
            }
        }
        return maxProfit;
    }
}
