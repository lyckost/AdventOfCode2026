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
    partTwo(src)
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

private fun partTwo(src: List<List<Int>>) {
    val graph = hashMapOf<Int, MutableSet<Int>>()
    for (line in src) {
        val parent = line[0]
        val values = graph.getOrDefault(parent, mutableSetOf())
        val connections = line.takeLast(line.size - 1)
        values.addAll(connections)
        graph[parent] = values
        for (c in connections) {
            val v = graph.getOrDefault(c, mutableSetOf())
            v.add(parent)
            graph[c] = v
        }
    }

    fun bfs(start: Int): Map<Int, Int> {
        val distances = mutableMapOf(start to 0)
        val queue = LinkedList<Int>()
        queue.add(start)
        while (queue.isNotEmpty()) {
            val node = queue.poll()
            for (ng in graph[node]!!) {
                if (ng in distances) continue
                distances[ng] = distances[node]!! + 1
                queue.add(ng)
            }
        }
        return distances
    }

    val corners = graph.keys.filter { graph[it]!!.size == 2 }
    val a = corners[0]
    val distA = bfs(a)
    val b = corners[1]
    val distB = bfs(b)
    val width = distA[b]!!

    val coords = mutableMapOf<Int, Pair<Int, Int>>()
    for (node in graph.keys) {
        val da = distA[node]!!
        val db = distB[node]!!
        val x = (da - db + width) / 2
        val y = da - x
        coords[node] = x to y
    }

    val (x1, y1) = coords[1]!!
    val (x2, y2) = coords[2]!!
    val (x, y) = coords[2026]!!
    val dx12 = x2 - x1
    val dy12 = y2 - y1

    val coord1 = 47 to 30
    val coord2 = 29 to 59
    val absoluteDx12 = coord2.first - coord1.first
    val absoluteDy12 = coord2.second - coord1.second
    val signX = absoluteDx12 / dx12
    val signY = absoluteDy12 / dy12
    val dx = x - x1
    val dy = y - y1
    val resultX = coord1.first + dx * signX
    val resultY = coord1.second + dy * signY

    println(resultX to resultY) // 41, 52
}

