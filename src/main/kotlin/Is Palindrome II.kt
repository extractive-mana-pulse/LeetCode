package org.example

fun main() {
    val sample = "aba"
    val solution = PalindromeII()
    val result = solution.validPalindrome(sample)
    println(result)
}

class PalindromeII {
    fun validPalindrome(s: String): Boolean {
        var l = 0
        var r = s.length - 1
        while(l < r) {
            if (s[l] != s[r]) {
                val skipL = s.substring(l + 1, r + 1)
                val skipR = s.substring(l, r)
                return skipL.reversed() == skipL || skipR.reversed() == skipR
            }
            l++
            r--
        }
        return true
    }
}