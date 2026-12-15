package org.example


fun main() {

}

class Solution {
    fun mergeAlternately(word1: String, word2: String): String {
        var i = 0
        var j = 0
        val sb = StringBuilder()

        while (i < word1.length && j < word2.length) {
            sb.append(word1[i++]).append(word2[j++])
        }
        if (i < word1.length) {
            sb.append(word1[i])
        }

        if (i < word2.length) {
            sb.append(word2[j])
        }

        return sb.toString()
    }
}