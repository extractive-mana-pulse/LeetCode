package org.example

fun main() {
    val a = listOf(
        Point(1, 2), Point(2, 3),
        Point(3, 5), Point(4, 1)
    )

    val b = listOf(
        Point(1, 4), Point(2, 6),
        Point(3, 7), Point(4, 8)
    )
    val solution = YandexInterview()
    val result = solution.sumSeries(a, b)
    println(result) // Output: [[3, 6], [8, 7]]
}


data class Point(
    val time: Int,
    val value: Int
)

class YandexInterview {
    fun sumSeries(a: List<Point>, b: List<Point>): List<Point> {
        var i = 0
        var j = 0
        var result = mutableListOf<Point>()
        var valueA = 0
        var valueB = 0
        while (i < a.size && j < b.size) {
            var time = 0
            if (i >= b.size || i < a.size && a[i].time <= b[j].time) {
                valueA = a[i].value
                time = a[i].time
                i++
            } else {
                valueB = b[j].value
                time = b[j].time
                j++
            }
            val value = valueA + valueB
            result.add(Point(time, value))
        }
        return result
    }
}