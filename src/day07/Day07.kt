package day07

import kotlin.io.path.Path
import kotlin.io.path.readLines

fun main() {
    val input = Path("src/Day07/day_07_input.txt").readLines()
    partOne(input)
}

private fun partOne(src: List<String>) {
    val (a, b) = findCoords(src, "SHOVEL")
    println("$a,$b") // 13317,17582
}

private fun findCoords(src: List<String>, word: String): Pair<Int, Int> {
    val line = src.first { it.startsWith("$word is") }
    return when {
        line.contains("at") -> parseCoords(line)
        line.contains("between") -> {
            val ar = line.substringAfter("between").trim().split("and")
            val a = findCoords(src, ar[0].trim())
            val b = findCoords(src, ar[1].trim())
            ((a.first + b.first) / 2) to ((a.second + b.second) / 2)
        }
        line.contains("from") -> {
            val from = line.substringAfter("from").trim()
            val offset = line.substringAfter("is")
                .substringBefore("from")
                .trim()
                .split(",")
                .map { it.toInt() }

            val (x, y) = findCoords(src, from)

            (x + offset[0]) to (y + offset[1])
        }
        else -> 0 to 0
    }
}

private fun parseCoords(line: String): Pair<Int, Int> {
    val ar = line.substringAfter("at")
        .trim()
        .split(',')
        .map { it.toInt() }
    return ar[0] to ar[1]
}
