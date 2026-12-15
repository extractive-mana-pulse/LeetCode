package org.example

fun main() {
    val sample = "YazaAay"
    val solution = StudentAttendanceRecord()
    val result = solution.checkRecord(sample)
    println(result)
}

class StudentAttendanceRecord {
    fun checkRecord(s: String): Boolean {
        val countA = s.count { it == 'A' }
        val countL = s.count { it == 'L' }
        return countA < 2 && countL < 3
    }
}