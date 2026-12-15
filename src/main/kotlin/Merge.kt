package org.example

fun main() {
    val nums1 = intArrayOf(1,2,3,0,0,0)
    val m = 3
    val nums2 = intArrayOf(2,4,5)
    val n = 3
    val solution = Merge()
    val result = solution.merge(nums1, m, nums2, n)
    println(nums1.contentToString())
}

class Merge {

    fun merge(nums1: IntArray, m: Int, nums2: IntArray, n: Int) {
        var i = m - 1 // Pointer for the end of the initialized part of nums1
        var j = n - 1 // Pointer for the end of nums2
        var k = m + n - 1 // Pointer for the end of nums1 (total length)

        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k] = nums1[i]
                i--
            } else {
                nums1[k] = nums2[j]
                j--
            }
            k--
        }

        // If any elements left in nums2, copy them
        while (j >= 0) {
            nums1[k] = nums2[j]
            j--
            k--
        }
    }
//    fun merge(nums1: IntArray, m: Int, nums2: IntArray, n: Int): Unit {
//        val nums1length = m + n
//        val expandedArray = IntArray(nums1length)
//
//        for (i in nums1.indices) {
//            expandedArray[i] = nums1[i]
//        }
//        println(expandedArray.contentToString())
//        var j = 0
//
//        for (i in expandedArray.indices) {
//            if (expandedArray[i] == 0 && j < nums2.size) {
//                expandedArray[i] = nums2[j]
//                j++
//            }
//        }
//        println(expandedArray.sorted().joinToString(","))
//    }
}