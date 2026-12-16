package Day11

import println
import kotlin.io.path.Path
import kotlin.io.path.readText

fun main() {
    fun part1(input: List<String>): Long {
        var acc = 2026L

        val regex = Regex("""acc = (acc|-?\d+) ([+-]) (acc|-?\d+)(?: if acc ([<>]) (-?\d+))?""")

        for (line in input) {
            if (line.isBlank()) continue

            val (left, operator, right, condition, threshold) = regex.matchEntire(line)?.destructured!!

            val shouldExecute = when (condition) {
                "<" -> acc < threshold.toLong()
                ">" -> acc > threshold.toLong()
                else -> true
            }

            if (shouldExecute) {
                val a = if (left == "acc") acc else left.toLong()
                val b = if (right == "acc") acc else right.toLong()

                acc = when (operator) {
                    "+" -> a + b
                    "-" -> a - b
                    else -> error("error")
                }
            }
        }

        return acc
    }

    val input = Path("src/Day11/Day11.txt").readText().trim().lines()
    part1(input).println()
}

