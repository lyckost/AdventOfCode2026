package day02

import kotlin.io.path.Path
import kotlin.io.path.readText

val input = Path("src/Day02/day_02_input.txt")

fun main() {
    val txt = input.readText().replace("\n", "")
    partOne(txt)
    partTwo(txt)
}

private fun partOne(src: String) {
    var prev = 'r'
    var count = 0
    for (ch in src) {
        count += calcDistance(prev, ch)
        prev = ch
    }
    println(count) // 3930
}

private fun partTwo(src: String) {
    val priority = "rvbgyo"
    val sorted = src.toCharArray().sortedBy { ch ->
        priority.indexOf(ch)
    }
    var prev = 'r'
    var count = 0
    for (ch in sorted) {
        count += calcDistance(prev, ch)
        prev = ch
    }
    println(count)
}

private fun calcDistance(prev: Char, current: Char): Int {
    if (prev == current) {
        return 6
    }
    val roygbv = "roygbv"
    val dist = roygbv.indexOf(prev) - roygbv.indexOf(current)
    if (dist < 0) {
        return dist * (-1)
    }
    return (dist - 6) * -1
}
