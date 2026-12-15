package org.example

fun main() {
    val list = (1..100).toList()
    val sum = list.sumWithTransform { it }
    val squaredSum = list.sumWithTransform { it * it }
    val sumOfEvenValues = list.sumWithTransform {
        if (it % 2 == 0) {
            it
        } else {
            0
        }
    }
    println(sumOfEvenValues)
    println(squaredSum)
    println(sum)
}

fun List<Int>.sumWithTransform(predicate: (Int) -> Int): Int {
    var total = 0
    for (number in this) {
        val item = predicate(number)
        total += item
    }
    return total
}