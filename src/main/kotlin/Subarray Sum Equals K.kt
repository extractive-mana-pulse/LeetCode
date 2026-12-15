package org.example

fun main() {
    val sample = intArrayOf(1,1,1)
    val k = 2
    val solution = SubarraySum()
    val result = solution.subarraySum(sample, k)
    println(result)
}

class SubarraySum {
    fun subarraySum(nums: IntArray, k: Int): Int {
        val map = mutableMapOf<Int, Int>()
        var sum = 0
        var count = 0

        // Initialize the map with the base case
        map[0] = 1 // This accounts for subarrays that sum to k from the start

        for (num in nums) {
            sum += num

            // Check if there's a previous sum that matches the current sum minus k
            if (map.containsKey(sum - k)) {
                count += map[sum - k]!!
            }

            // Update the map with the current sum
            map[sum] = map.getOrDefault(sum, 0) + 1
        }

        return count
    }
//    fun subarraySum(nums: IntArray, k: Int): Int {
//        for (i in nums.indices) {
//            for (j in i + 1 until nums.size) {
//                if (nums[i] == k && nums[j] == k) {
//                    return i
//                } else {
//                    val sum = nums[i] + nums[j]
//                    when {
//                        sum == k -> return i
//                    }
//                }
//            }
//        }
//        return -1
//    }
}