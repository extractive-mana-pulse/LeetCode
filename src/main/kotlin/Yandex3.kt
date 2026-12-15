package org.example

// последовательно идущие единицы
fun main() {
    val n = readln().toInt()
    val intArray = IntArray(n)

    for(i in 0 until n) {
        intArray[i] = readln().toInt()
    }

    var maxLength = 0
    var currLength = 0
    for(i in intArray){
        if (i == 1){
            currLength += 1
        }
        else {
            maxLength = maxOf(maxLength, currLength)
            currLength = 0
        }
    }
    maxLength = maxOf(maxLength, currLength)

    println(maxLength)
}