package org.example

fun main() {
    val sample = intArrayOf(1,2,3,1)
    val solution = ContainsDuplicate()
    val result = solution.containsDuplicate(sample)
    println(result)
}
class ContainsDuplicate {
    fun containsDuplicate(nums: IntArray): Boolean {
        val x = mutableSetOf<Int>()
        for (i in nums.indices) {
            if (x.contains(nums[i])) {
                return true
            }
        }
        return false
        // return nums.distinctBy { it }.size != nums.size
    }
}