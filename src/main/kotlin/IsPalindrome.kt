package org.example

fun main() {
    val s = "A man, a plan, a canal: Panama"
    val solution = Palindrome()
    val result = solution.isPalindrome(s)
    println(result)
}

class Palindrome {
    fun isPalindrome(s: String): Boolean {
        val re = Regex("[^A-Za-z0-9 ]")
        val cleanS = re.replace(s, "")
        val cleanSpaceS = cleanS.replace(" ", "")
        return cleanSpaceS.lowercase().reversed() == cleanSpaceS.lowercase()
    }
}

// solution with 2 pointer approach
//class Solution {
//    fun isPalindrome(s: String): Boolean {
//        var left = 0
//        var right = s.length -1
//
//        while (left < right) {
//
//            while (left < right && !s[left].isLetterOrDigit()) left++
//            while (left < right && !s[right].isLetterOrDigit()) right--
//            if (s[left].lowercaseChar() != s[right].lowercaseChar()) return false
//            left++
//            right--
//        }
//
//        return true
//    }
//
//}