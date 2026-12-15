package org.example

// Given a string columnTitle that represents the column title as appears in an Excel sheet, return its corresponding column number.
// For example:
// A -> 1
// B -> 2
// C -> 3
// ...
// Z -> 26
// AA -> 27
// AB -> 28
// ...
fun main() {
    val readOnlyShapes = listOf("some","some","some","some","some")
    println(readOnlyShapes.first())
    val sample = "ABC"
    val solution = Exel()
    val result = solution.titleToNumber(sample)
    println(result)
}

class Exel {
    fun titleToNumber(columnTitle: String): Int {
        var columnNumber = 0
        for (char in columnTitle) {
            val value = char - 'A' + 1
            columnNumber = columnNumber * 26 + value
        }
        return columnNumber
    }
}