package org.example

fun main() {
    val sample = "Hello World"
    val solution = LengthOfLast()
    val result = solution.lengthOfLastWord(sample)
    println(result)
}

class LengthOfLast {
    fun lengthOfLastWord(s: String): Int {
        val n = s.length - 1
        var counter = 0

        for (i in n downTo 0) {
            if (s[i] != ' ') counter++
            if (s[i] == ' ' && counter != 0) break
        }
        return counter
        // return s.trim().split("\\s+".toRegex()).last().length
    }
}