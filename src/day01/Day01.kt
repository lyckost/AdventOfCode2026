package day01

import java.util.PriorityQueue
import kotlin.io.path.Path
import kotlin.io.path.readLines

val input = Path("src/Day01/day_01_input.txt")

fun main() {
    val lines = input.readLines()
    partOne(lines)
    partTwo(lines)
}

private fun partOne(lines: List<String>) {
    val map = hashMapOf<Int, Int>()
    val maxHeap = PriorityQueue<Pair<Int, Int>> { p1, p2 -> p2.second - p1.second }
    for (line in lines) {
        val k = line.toInt()
        val count = map.getOrDefault(k, 0) + 1
        map[k] = count
    }
    for (entry in map) {
        maxHeap.offer(entry.key to entry.value)
    }
    val a = maxHeap.poll().first
    val b = maxHeap.poll().first
    val c = maxHeap.peek().first
    val res = a * b * c
    println(res) // 236505828
}

private fun partTwo(lines: List<String>) {
    val map = hashMapOf<Int, Int>()
    val minHeap = PriorityQueue<Pair<Int, Int>> { p1, p2 -> p1.second - p2.second }
    for (line in lines) {
        val k = line.toInt()
        val count = map.getOrDefault(k, 0) + 1
        map[k] = count
    }
    for (entry in map) {
        minHeap.offer(entry.key to entry.value)
    }
    val a = minHeap.poll().first
    val b = minHeap.poll().first
    val c = minHeap.peek().first
    val res = a * b * c
    println(res) // 275757876
}
