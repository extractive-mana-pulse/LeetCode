package org.example

fun main() {
    val nums = intArrayOf(3,2,2,3)
    val targetNumber = 2
    val solution = RemoveElement()
    val result = solution.removeElement(nums,targetNumber)
    println(result)

}

class RemoveElement {
    fun removeElement(nums: IntArray, `val`: Int): Int {
        var k = 0
        for (i in nums.indices) {
            if (nums[i] == `val`) {
                nums[k++] = nums[i]
            }
        }
        return k
    }
}