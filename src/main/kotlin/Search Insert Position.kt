package org.example

fun main() {
    val sample = intArrayOf(1,3,5,6,2,4,6,647,679,78)
    val target = 7
    val solution = SearchInsert()
    val result = solution.searchInsert(sample, target)
    println(result)
}

class SearchInsert {
    // first scenario binary search approach: time complexity O(logN), space complexity O(1)
//    fun searchInsert(nums: IntArray, target: Int): Int {
//        var l = 0
//        var r = nums.size - 1
//
//        while (l <= r) {
//            val mid = (l + r) / 2
//            if (nums[mid] == target) {
//                return mid
//            } else if (nums[mid] < target) {
//                l = mid + 1
//            } else {
//                r = mid - 1
//            }
//        }
//        return l
//    }
    // second scenario brute force approach: time complexity O(N), space complexity O(1)
    fun searchInsert(nums: IntArray, target: Int): Int {
        for (i in nums.indices) {
            if (nums[i] >= target) {
                return i
            }
        }
        return nums.size
    }
}