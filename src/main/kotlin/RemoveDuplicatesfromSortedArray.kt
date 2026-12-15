package org.example

class RemoveDuplicatesFromSortedArray {

    fun removeDuplicates(nums: IntArray): Int {
        var k = 0
        for (i in nums.indices) {
            nums[i].xor(nums[k])
        }
        return k
    }

}