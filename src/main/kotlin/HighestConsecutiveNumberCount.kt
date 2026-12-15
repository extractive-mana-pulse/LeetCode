package org.example

fun main() {
    val input = readln()

    var maxCounter = 1
    var consecutiveCounter = 1

    for (i in 0 until input.length - 1) {
        if (input[i] == input[i + 1]) {
            consecutiveCounter++
            if (consecutiveCounter > maxCounter) {
                maxCounter = consecutiveCounter
            }
        } else {
            consecutiveCounter = 1
        }
    }
}