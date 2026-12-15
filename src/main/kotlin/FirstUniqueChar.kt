package org.example


// Given a string s, find the first non-repeating character in it and return its index. If it does not exist, return -1.
// Example
// Input: s = "leetcode"
// Output: 0
// Explanation:
// The character 'l' at index 0 is the first character that does not occur at any other index.

fun main() {
    val sample = "loveleetcode"
    val solution = UniqueCharacter()
    val result = solution.firstUniqueChar(sample)
    println(result)
}

class UniqueCharacter {
    fun firstUniqueChar(s: String): Int {

        val charCount = mutableMapOf<Char, Int>()

        // Count occurrences of each character
        for (char in s) {
            charCount[char] = charCount.getOrDefault(char, 0) + 1
        }

        // Find the first non-repeating character
        for (i in s.indices) {
            if (charCount[s[i]] == 1) {
                return i
            }
        }

        return -1
    }
}

// TODO("This solution is optimal only in these cases when input is not large, otherwise it's not good code!")
//class UniqueCharacter2 {
//    fun firstUniqueChar(s: String): Int {
//        for (i in s.indices) {
//            var count = 0
//            for (j in s.indices) {
//                if (s[i] == s[j]) {
//                    count++
//                }
//            }
//            if (count == 1) {
//                return i
//            }
//        }
//        return -1
//    }
//}