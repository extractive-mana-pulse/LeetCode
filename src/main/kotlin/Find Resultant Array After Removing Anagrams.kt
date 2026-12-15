package org.example

private fun String.lexicographic() = String(toCharArray().apply { sort() })

fun main() {
    val sample = arrayOf("abba","baba","bbaa","cd","cd")
    val solution = RemoveAnagrams()
    val result = solution.removeAnagrams(sample)
    println(result)
}

class RemoveAnagrams {
    fun removeAnagrams(words: Array<String>): List<String> {
        if (words.isEmpty()) return emptyList()

        val result = mutableListOf<String>()
        result.add(words[0])

        for (i in 1 until words.size) {
            if (!isAnagram(words[i], words[i-1])) {
                result.add(words[i])
            }
        }
        return result
    }

    private fun isAnagram(s: String, t: String): Boolean {
        return s.length == t.length && t.lexicographic() == s.lexicographic()
    }
}