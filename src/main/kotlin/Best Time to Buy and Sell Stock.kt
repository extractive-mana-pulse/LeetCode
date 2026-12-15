package org.example

// You are given an array prices where prices[i] is the price of a given stock on the ith day.
// You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock.
// Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.

fun main() {
    val prices = intArrayOf(1,3,5,2,4) // indexes are: 0 = 1, 1 = 3, 2 = 5, 3 = 2, 4 = 4
    val solution = BuyAndSell()
    val result = solution.maxProfit(prices)
    print(result)
}

class BuyAndSell {
    fun maxProfit(prices: IntArray): Int {
        var max = Int.MAX_VALUE
        var min = Int.MIN_VALUE
        for (i in prices) {
            if (i < max) {
                min = i
                max = i
            }
            if (i > min) {
                min = i

            }
            min = maxOf(min, min - max)
        }
        return min
    }
}