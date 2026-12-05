package day05

import kotlin.io.path.Path
import kotlin.io.path.readText
import kotlin.text.replace

val input = Path("src/Day05/day_05_input.txt")

fun main() {
    val src = input.readText().replace("\n", "").split(" ").map { it.removeSurrounding("[", "]") }
    partOne(src)
    partTwo(src)
}

private fun partOne(src: List<String>) {
    val set = mutableSetOf<Int>()
    fun bt(acc: MutableList<String>) {
        if (acc.size < 4) {
            val res = parseAndCalculate(acc)
            if (res !in set) {
                set.add(res)
            }
            if (acc.size == 3) {
                return
            }
        }
        for (i in src) {
            acc.add(i)
            bt(acc.toMutableList())
            acc.removeLast()
        }
    }
    bt(mutableListOf())
    println(set.sum()) // 21505
}

private fun partTwo(src: List<String>) {
    val set = mutableSetOf<Int>()
    val cache = mutableSetOf<Int>()
    fun bt(acc: MutableList<String>) {
        val res = parseAndCalculate(acc)
        if (res >= 10000 || !cache.add(res)) {
            return
        }
        if (res !in set) {
            set.add(res)
        }
        for (i in src) {
            acc.add(i)
            bt(acc)
            acc.removeLast()
        }
    }
    bt(mutableListOf())
    println(set.sum()) // 39105514
}

private fun parseAndCalculate(list: List<String>): Int {
    var result = "0"
    for (input in list) {
        when {
            input.contains("->") -> {
                val a = input.substringBefore('-')
                val b = input.substringAfter('>')
                result = result.replace(a, b)
            }

            input.contains('/') -> {
                val a = result.toIntOrNull() ?: 0
                val b = input.substringAfter('/').toInt()
                result = (a / b).toString()
            }

            input.contains('*') -> {
                val a = result.toIntOrNull() ?: 0
                val b = input.substringAfter('*').toInt()
                result = (a * b).toString()
            }

            input == "bksp" -> {
                result = result.dropLast(1)
            }

            input == "oct" -> {
                var a = result.toIntOrNull() ?: 0
                var b = 0
                var i = 1
                while (a > 0) {
                    val r = a % 8
                    b += r * i
                    a /= 8
                    i *= 10
                }
                result = b.toString()
            }

            else -> {
                if (result == "0") {
                    result = input
                } else {
                    result += input
                }
            }
        }
    }
    if (result.isEmpty()) {
        return 0
    }
    return result.toInt()
}
