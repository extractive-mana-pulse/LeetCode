package org.example

fun longestIncreasingSubsequence(arr: IntArray): Int {
    if (arr.isEmpty()) return 0

    val dp = IntArray(arr.size) { 1 }

    for (i in 1 until arr.size) {
        for (j in 0 until i) {
            if (arr[j] < arr[i]) {
                dp[i] = maxOf(dp[i], dp[j] + 1)
            }
        }
    }

    return dp.maxOrNull() ?: 0
}

// Example usage:
fun main() {
    val arr = intArrayOf(10, 22, 9, 33, 21, 50, 41, 60, 80)
    println("Length of longest increasing subsequence is: ${longestIncreasingSubsequence(arr)}")
}