class Solution:
    def maxProfit(self, prices: list[int]) -> int:
        cur_min, max_profit = float('inf'), 0
        for price in prices:
             cur_min = min(cur_min, price)
             max_profit = max(max_profit, price - cur_min)
        return max_profit