class Solution {
// Sliding window: left = buy day, right = sell day
// Cue: buy before sell, max profit, one pass
public int maxProfit(int[] prices) {
    int left = 0, maxP = 0;
    for (int right = 1; right < prices.length; right++) {
        if (prices[right] < prices[left]) {
            left = right;                       // 更便宜，换到这天买
        } else {
            maxP = Math.max(maxP, prices[right] - prices[left]);  // 算一次利润
        }
    }
    return maxP;
}    
}
