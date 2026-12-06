package day06

import java.util.LinkedList
import kotlin.io.path.Path
import kotlin.io.path.readLines

fun main() {
    val input = Path("src/Day06/day_06_input.txt").readLines()
    val src = mutableListOf<List<Int>>()
    var max = Int.MIN_VALUE
    for (line in input) {
        val parent = line.substringBefore('-').toInt()
        val connections = line.substringAfter('-').split(',').map { it.toInt() }
        val temp = listOf(parent) + connections
        src.add(temp)
        max = Math.max(temp.max(), max)
    }
    partOne(src, max)
}

private fun partOne(src: List<List<Int>>, n: Int) {
    val graph = hashMapOf<Int, MutableSet<Int>>()
    val degree = Array(n + 1) { 0 }
    for (line in src) {
        val parent = line[0]
        val values = graph.getOrDefault(parent, mutableSetOf())
        val connections = line.takeLast(line.size - 1)
        values.addAll(connections)
        graph[parent] = values
        degree[parent] = values.size
        for (c in connections) {
            val v = graph.getOrDefault(c, mutableSetOf())
            v.add(parent)
            graph[c] = v
            degree[c] = v.size
        }
    }

    val queue = LinkedList<Int>()
    for (i in 0..n - 1) {
        if (degree[i] == 2) {
            queue.add(i)
            degree[i] = 0
        }
    }

    var lastNode = 0
    while (queue.isNotEmpty()) {
        val levelSize = queue.size
        for (i in 0..levelSize - 1) {
            val node = queue.poll()
            val ngh = graph[node] ?: emptySet()
            for (ng in ngh) {
                if (degree[ng] > 0) {
                    degree[ng]--
                    queue.add(ng)
                    lastNode = ng
                }
            }
        }
    }
    println(lastNode) // 538
}

