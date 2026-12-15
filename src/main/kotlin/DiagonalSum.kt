package org.example

fun main() {
    val sample = arrayOf(
        intArrayOf(1, 2, 3),
        intArrayOf(5, 6, 7),
        intArrayOf(1, 2, 3),
    )
    val solution = DiagonalSum()
    val result = solution.diagonalSum(sample)
    println(result)
}

class DiagonalSum {
    fun diagonalSum(mat: Array<IntArray>): Int {
        var sum = 0

        for (i in mat.indices) {
            sum += mat[i][i] // Primary diagonal
            if (i != mat.size - 1 - i) { // Avoid double counting the center element in odd-sized matrices
                sum += mat[i][mat.size - 1 - i] // Secondary diagonal
            }
        }
        return sum
    }
}