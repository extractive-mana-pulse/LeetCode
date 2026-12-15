package org.example

import kotlin.math.max

fun main() {
    val sample = intArrayOf(7,1,5,4)
    val solution = MaximumDiff()
    val result = solution.maximumDifference(sample)
    println(result)
}

class MaximumDiff {
    fun maximumDifference(nums: IntArray): Int {
        var minVal = Int.MAX_VALUE
        var maxDiff = -1
        for (i in nums) {
            if (i > minVal) {
                maxDiff = max(maxDiff, i - minVal)
            } else {
                minVal = i
            }
        }
        return maxDiff
    }
}