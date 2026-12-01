package Day01

import println
import kotlin.io.path.Path
import kotlin.io.path.readText

fun main() {
    fun part1(input: List<String>): Int {
        return input.groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .take(3)
            .map { it.key.toInt() }
            .reduce(Int::times)
    }

    val input = Path("src/Day01/Day01.txt").readText().trim().lines()
    part1(input).println()
}
