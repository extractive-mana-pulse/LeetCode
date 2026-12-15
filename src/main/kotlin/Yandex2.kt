package org.example

fun main() {
    val n = readln().toInt()
    generateParentheses(n, "", 0, 0)
}

fun generateParentheses(n: Int, current: String, open: Int, close: Int) {
    if (current.length == 2 * n) {
        println(current)
        return
    }
    if (open < n) {
        generateParentheses(n, "$current(", open + 1, close)
    }
    if (close < open) {
        generateParentheses(n, "$current)", open, close + 1)
    }
}