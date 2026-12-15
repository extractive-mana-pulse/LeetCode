package org.example


// The power of the string is the maximum length of a non-empty substring that contains only one unique character.
// Given a string s, return the power of s.

// Example 1:
// Input: s = "leetcode"
// Output: 2
// Explanation: The substring "ee" is of length 2 with the character 'e' only.

fun main() {
    val sample = "leetcode"
    val solution = ConsecutiveChars()
    val result = solution.maxPower(sample)
    println(result)
}

class ConsecutiveChars {
    fun maxPower(s: String): Int {
        var max = 0
        var count = 0
        var previous = ' '
        for (c in s) {
            if (previous != c) {
                count = 0
                previous = c
            }
            count++
            max = maxOf(max, count)
        }
        return max
    }
}