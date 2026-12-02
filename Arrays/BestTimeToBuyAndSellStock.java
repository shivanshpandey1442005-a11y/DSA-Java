// LeetCode 121: Best Time to Buy and Sell Stock
// Approach: Greedy
// Time Complexity: O(n)
// Space Complexity: O(1)

public class BestTimeToBuyAndSellStock {

    public int maxProfit(int[] prices) {

        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {
            minPrice = Math.min(minPrice, price);
            maxProfit = Math.max(maxProfit, price - minPrice);
        }

        return maxProfit;
    }
}
