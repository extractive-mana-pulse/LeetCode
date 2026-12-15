package org.example

fun main() {
    val sample = 24
    val solution = PerfectSquare()
    val result = solution.isPerfectSquare(sample)
    println(result)
}

class PerfectSquare {

    fun isPerfectSquare(num: Int): Boolean {
        if (num < 0 || num <= 1) return true
        var l = 0
        var r = num / 2

        while (l <= r) {
            val mid = l + (r - l) / 2
            val square = mid * mid

            when {
                square == num -> return true
                square > num -> r = mid - 1
                else -> l = mid + 1
            }
        }
        return false
    }
}