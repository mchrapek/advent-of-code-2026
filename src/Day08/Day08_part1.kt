package Day08

import println
import kotlin.io.path.Path
import kotlin.io.path.readText

fun main() {
    fun part1(input: List<String>): String {
        val seed = input[0].removePrefix("Seed: ")
        val start = input[1].removePrefix("Password start: ").toInt()
        val length = input[2].removePrefix("Password length: ").toInt()

        var extendedSeed = seed
        var index = 0

        do {
            val substring = extendedSeed.substring(index, index + index + 1)
            extendedSeed += substring.reversed()

            index++
        } while (extendedSeed.length < start + length)

        return extendedSeed.substring(start - 1, start + length - 1)
    }

    val input = Path("src/Day08/Day08.txt").readText().trim().lines()
    part1(input).println()
}
