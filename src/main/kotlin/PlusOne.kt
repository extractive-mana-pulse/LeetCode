package org.example

//  You are given a large integer represented as an integer array digits, where each digit[i] is the ith digit of the integer.
//  The digits are ordered from most significant to the least significant in left-to-right order.
//  The large integer does not contain any leading 0's.
//

// 1) 1,2,3 = 123 + 1 = 124 -> 1,2,4

fun main() {
    val sample = intArrayOf(1,2,3)
    val solution = PlusOne()
    val result = solution.plusOne(sample)
    println(result.joinToString())
}

class PlusOne {
    fun plusOne(digits: IntArray): IntArray {

        for (i in digits.indices.reversed()) {
            if (digits[i] < 9) {
                digits[i]++
                return digits
            }
            digits[i] = 0
        }


        return intArrayOf(1) + digits
    }
}