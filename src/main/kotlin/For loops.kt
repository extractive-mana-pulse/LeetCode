package org.example


fun main() {
//In Kotlin, you can manipulate arrays using various forms of `for` loops.
// Below are different cases demonstrating how to use index manipulation with arrays.

//### 1. Basic `for` Loop
//This loop iterates through each index of the array.


    val numbers = arrayOf(10, 20, 30, 40, 50)

    for (i in numbers.indices) {
        println("Index: $i, Value: ${numbers[i]}")
    }


//### 2. `for` Loop with Explicit Index
//You can also specify the range of indices explicitly.


    for (i in 0 until numbers.size) {
        println("Index: $i, Value: ${numbers[i]}")
    }


//### 3. `forEachIndexed`
//This function allows you to iterate through an array with both the index and the value.


    numbers.forEachIndexed { index, value ->
        println("Index: $index, Value: $value")
    }


//### 4. Reverse Loop
//You can loop through the array in reverse order by manipulating the index.


    for (i in numbers.size - 1 downTo 0) {
        println("Index: $i, Value: ${numbers[i]}")
    }


//### 5. Conditional Index Manipulation
//You can conditionally manipulate the index inside the loop.

    for (i in numbers.indices) {
        if (numbers[i] > 30) {
            println("Value greater than 30 at Index: $i, Value: ${numbers[i]}")
        }
    }

//### 6. Step in Loop
//You can use a step to skip indices.

    for (i in numbers.indices step 2) {
        println("Index: $i, Value: ${numbers[i]}")
    }


//### 7. Nested Loop with Index Manipulation
//You can also use nested loops where the inner loop accesses the array using an index.

    for (i in numbers.indices) {
        for (j in numbers.indices) {
            println("Outer Index: $i, Inner Index: $j, Values: ${numbers[i]}, ${numbers[j]}")
        }
    }

//### Summary
//These examples show various ways to manipulate indices while iterating over an array in Kotlin.
// You can choose the method that best fits your needs, whether it's a simple iteration, conditional checks, or complex nested loops.
}