package org.example

fun main() {
    val sample = intArrayOf(1,2,5,2,3)
    val target = 2
    val solution = TargetIndices()
    val result = solution.targetIndices(sample, target)
    println(result)
}

class TargetIndices {
    // binary search approach
    fun targetIndices(nums: IntArray, target: Int): List<Int> {
        nums.sort()
        var l = 0
        var r = nums.lastIndex

        while (l <= r) {

            val m = l + (r - l) / 2

            when {
                nums[m] > target -> r = m - 1
                nums[m] < target -> l = m + 1
                else -> {
                    l = m
                    r = m
                    while (l - 1 >= 0 && nums[l - 1] == target) l--
                    while (r + 1 < nums.size && nums[r + 1] == target) r++
                    return (l..r).toList()
                }
            }
        }
        return emptyList()
//        brute force approach
//        nums.sort()
//        val result = mutableListOf<Int>()
//        for(i in nums.indices) {
//            if(nums[i] == target) {
//                result.add(i)
//            }
//        }
//        return result
    }
}