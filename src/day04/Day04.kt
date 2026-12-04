package day04

import kotlin.io.path.Path
import kotlin.io.path.readLines

val input = Path("src/Day04/day_04_input.txt")

fun main() {
    val src = input.readLines()
    partOne(src)
    partTwo(src)
}

private fun partOne(src: List<String>) {
    var count = 0
    for (line in src) {
        count += countPatternLength(line)
    }
    println(count) // 8052
}

private fun partTwo(src: List<String>) {
    val oneline = StringBuilder()
    for (line in src) {
        oneline.append(line)
    }
    val count = countPatternLength(oneline.toString())
    println(count) // 1984
}

private fun countPatternLength(line: String): Int {
    for (window in 1..line.length) {
        val pattern = CharArray(window) { '?' }
        var valid = true

        for (i in 0..line.length - 1) {
            val ch = line[i]
            val j = i % window

            if (ch == '?') {
                continue
            }

            if (pattern[j] == '?') {
                pattern[j] = ch
                continue
            }
            if (pattern[j] != ch) {
                valid = false
                break
            }
        }

        if (valid) {
            return window
        }
    }

    return 0
}
