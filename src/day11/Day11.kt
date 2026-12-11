package day11

import kotlin.io.path.Path
import kotlin.io.path.readLines

fun main() {
    val input = Path("src/Day11/day_11_input.txt").readLines()
    partOne(input)
}

private fun partOne(src: List<String>) {
    println(calc(src, 2026)) // 52441359
}

private fun calc(src: List<String>, x: Int): Long {
    var res = x.toLong()

    fun value(s: String): Long {
        return if (s == "acc") res else s.toLong()
    }
    for (line in src) {
        val parts = line.split(" if ")

        if (parts.size == 2) {
            val (left, op, right) = parts[1].split(" ")

            val valid = when (op) {
                "<" -> value(left) < value(right)
                ">" -> value(left) > value(right)
                else -> error("error")
            }

            if (!valid) continue
        }

        val (left, op, right) = parts[0]
            .substringAfter("= ")
            .split(" ")

        res = when (op) {
            "+" -> value(left) + value(right)
            "-" -> value(left) - value(right)
            else -> error("error")
        }
    }
    return res
}
