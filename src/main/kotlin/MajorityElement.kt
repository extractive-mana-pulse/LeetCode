package org.example

// TODO(solution that I do not understand clearly. learn it later!)
// Given an array nums of size n, return the majority element.
// The majority element is the element that appears more than ⌊n / 2⌋ times.
// You may assume that the majority element always exists in the array.


fun main() {
    val sample = intArrayOf(2,3,3)
    val solution = MajorityElement()
    val result = solution.majorityElement(sample)
    println(result)
}

class MajorityElement {
    fun majorityElement(nums: IntArray): Int {
        var candidate = nums[0]
        var count = 1

        for (i in 1 until nums.size) {
            if (nums[i] == candidate) {
                count++
            } else {
                count--
                if (count == 0) {
                    candidate = nums[i]
                    count = 1
                }
            }
        }
        return candidate
    }
}