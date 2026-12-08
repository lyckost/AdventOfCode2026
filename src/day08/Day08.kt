package day08

import kotlin.io.path.Path
import kotlin.io.path.readLines

fun main() {
    val input = Path("src/Day08/day_08_input.txt").readLines()
    val (a, b, c) = convert(input)
    partOne(a, b, c)
}

private fun convert(src: List<String>): Triple<String, Int, Int> {
    val seed = src[0].substringAfter(":").trim()
    val start = src[1].substringAfter(":").trim().toInt()
    val length = src[2].substringAfter(":").trim().toInt()
    return Triple(seed, start, length)
}

private fun partOne(seed: String, start: Int, length: Int) {
    val password = StringBuilder(seed)
    val total = start + length
    var appendSize = 1
    var p = 0
    while (password.length <= total) {
        var temp = ""
        for (i in p..p + appendSize - 1) {
            temp += password[i]
        }
        password.append(temp.reversed())
        appendSize++
        p++
    }
    val res = password.substring(start - 1, start + length - 1)
    println(res)
}
