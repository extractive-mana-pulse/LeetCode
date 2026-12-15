package org.example

fun main() {
    val sample = 16
    val solution = PowerOfFour()
    val result = solution.isPowerOfFour(sample)
    println(result)
}

class PowerOfFour {
    fun isPowerOfFour(n: Int): Boolean {
//        first approach
//        if(n == 1) return true
//        if(n <= 0) return false
//        var d = n
//        while(d > 1) {
//            if (d % 4 != 0) {
//                return false
//            }
//            d /= 4
//        }
//        return true
//        second approach
        if (n == 1) return true
        if (n <= 0) return false
        return n % 4 == 0 && isPowerOfFour(n / 4)
    }
}