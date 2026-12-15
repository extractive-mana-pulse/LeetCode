package org.example

fun main() {
    val sample = "Let's take LeetCode contest"
    val solution = ReverseWord()
    val result = solution.reverseWords(sample)
    println(result)
}

class ReverseWord {
    fun reverseWords(s: String): String {
        // first approach.
        return s.split(" ").joinToString(" ") { it.reversed() }
        // second approach
//        val c = s.toCharArray()
//        var l = 0
//        val n = c.size
//
//        for (i in 0 until n) {
//            if (c[i] == ' ' || i == n - 1) {
//                var r = if (c[i] == ' ') i - 1 else i
//                while (l < r) {
//                    val tmp = c[l]
//                    c[l] = c[r]
//                    c[r] = tmp
//                    l++
//                    r--
//                }
//                l = i + 1
//            }
//        }
//        return String(c)
    }
}