package day03

import kotlin.io.path.Path
import kotlin.io.path.readLines

val input = Path("src/Day03/day_03_input.txt").readLines()

fun main() {
    val lines = input
    partOne(lines)
    partTwo(lines)
}

private fun partOne(lines: List<String>) {
    val textMatrix = lines.map { string ->
        string.toCharArray().map { it }
    }
    var count = 0
    val rowSize = textMatrix.first().size
    val columnSize = textMatrix.size
    for (y in 0..rowSize - 1) {
        for (x in 0..columnSize - 1) {
            if (textMatrix[y][x] == '#') {
                var d = 1
                while (x + d < columnSize && y + d < rowSize) {
                    if (textMatrix[y][x + d] == '#' && textMatrix[y + d][x] == '#'
                        && textMatrix[y + d][x + d] == '#'
                    ) {
                        count++
                    }
                    d++
                }
            }
        }
    }
    println(count) // 300
}

private fun partTwo(lines: List<String>) {
    val textMatrix = lines.map { string ->
        string.toCharArray().map { it }
    }
    var count = 0
    val rowSize = textMatrix.size
    val columnSize = textMatrix.first().size

    for (y in 0..rowSize - 1) {
        for (x in 0..columnSize - 1) {
            if (textMatrix[y][x] == '#') {
                for (dx in 1..columnSize - x - 1) {
                    for (dy in 0..rowSize - y - 1) {
                        val x1 = x + dx
                        val y1 = y + dy

                        if (textMatrix[y1][x1] == '#') {
                            val x2 = x - dy
                            val y2 = y + dx
                            val x3 = x1 - dy
                            val y3 = y1 + dx
                            if (x2 >= 0 && x2 < columnSize && y2 >= 0 && y2 < rowSize
                                && x3 >= 0 && x3 < columnSize && y3 >= 0 && y3 < rowSize
                                && textMatrix[y2][x2] == '#' && textMatrix[y3][x3] == '#'
                            ) {
                                count++
                            }
                        }
                    }
                }
            }
        }
    }
    println(count) // 1219
}
