package org.example


fun main() {
    val sample = 41
    val solution = ClimbingStairs()
    val result = solution.climbStairs(sample)
    println(result)
}
class ClimbingStairs {
    fun climbStairs(n: Int): Int {
//        just because this is recursive for large data it's not good enough.
//        when (n) {
//            1 -> return 1
//            2 -> return 2
//            3 -> return 3
//        }
//        return climbStairs(n - 1) + climbStairs(n - 2)

//        second approach: dynamic programming.
        if (n <= 2) return n

        val dp = IntArray(n + 1)
        dp[1] = 1
        dp[2] = 2

        for (i in 3..n) {
            dp[i] = dp[i - 1] + dp[i - 2]
        }
        return dp[n]
    }
}