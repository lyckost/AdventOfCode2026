package day10

import kotlin.io.path.Path
import kotlin.io.path.readText

private fun parseInput(src: String): List<Array<CharArray>> {
    return src.trim()
        .split(Regex("\\r?\\n\\s*\\r?\\n"))
        .map { grid ->
            grid.lines()
                .map { it.toCharArray() }
                .toTypedArray()
        }
}

fun main() {
    val grids = parseInput(Path("src/Day10/day_10_input.txt").readText())
    partOne(grids)
}

private fun partOne(src: List<Array<CharArray>>) {
    var res = 1L
    for (grid in src) {
        var sum = 0
        for (i in 0..grid.size - 1) {
            for (j in 0..grid[i].size - 1) {
                if (grid[i][j] == '@') {
                    sum += findShortestPath(grid, i, j)
                }
            }
        }
        res *= sum
    }
    println(res)
}

private fun findShortestPath(grid: Array<CharArray>, startX: Int, startY: Int): Int {
    var moves = Int.MAX_VALUE

    val cache = Array(grid.size) {
        IntArray(grid[it].size) { Int.MAX_VALUE }
    }

    fun dfs(i: Int, j: Int, count: Int) {
        if (i < 0 || i >= grid.size || j < 0 || j >= grid[0].size) {
            return
        }
        if (grid[i][j] == '#') {
            return
        }
        if (count >= cache[i][j] || count >= moves) {
            return
        }
        cache[i][j] = count

        if (grid[i][j] == 'S') {
            moves = Math.min(count, moves)
            return
        }

        dfs(i + 1, j, count + 1)
        dfs(i - 1, j, count + 1)
        dfs(i, j + 1, count + 1)
        dfs(i, j - 1, count + 1)
    }
    dfs(startX, startY, 0)

    return moves
}
