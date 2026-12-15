package org.example

private fun String.lexicographic() = String(toCharArray().apply { sort() })

fun main() {
    val s = "rat"
    val t = "car"
    val solution = Anagram()
    val result = solution.isAnagram(s,t)
    println(result)
}

class Anagram {
    // this is done for LinkedIn challenge C3. git via UI, was step 1
    // this is done for LinkedIn challenge C3. git via UI, was step 2
    // this is done for LinkedIn challenge C3. git via UI, was step 3
    fun isAnagram(s: String, t: String): Int {
        if(t.length == s.length && t.lexicographic() == s.lexicographic()) {
            return 1
        }
        return 0
    }
}