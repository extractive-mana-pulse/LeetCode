package org.example

// Given two integer arrays nums1 and nums2, return an array of their intersection.
// Each element in the result must be unique, and you may return the result in any order.
// Example 1:
// Input: nums1 = [1,2,2,1], nums2 = [2,2]
// Output: [2]

// надо взять то что пересекается. в первом примере с первого массива есть 2 который пересекается со вторым массивом.
// но на втором массиве 2, 2 штук а условия задачи говорит брать unique(distinct) чтобы избежать дупликатов.
fun main() {
    val nums1 = intArrayOf(4,9,5)
    val nums2 = intArrayOf(9,4,9,8,4)
    val solution = Intersection2Arrays()
    val result = solution.intersection(nums1, nums2)
    println(result.joinToString(separator = ","))
}

class Intersection2Arrays {
    fun intersection(nums1: IntArray, nums2: IntArray): IntArray {
        val set = nums1.toSet()
        val result = HashSet<Int>()


        for (num in nums2) {
            if (set.contains(num)) {
                result.add(num)
            }
        }
        return result.toIntArray()
    }
}