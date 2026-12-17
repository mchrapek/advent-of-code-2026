package Day08

import println
import kotlin.io.path.Path
import kotlin.io.path.readText

fun main() {
    // X = 1 + 2 + 3 + ... + (n-1) + n
    // X = n + (n-1) + ... + 3 + 2 + 1
    // 2X = n(n+1)
    // X = n(n+1) / 2
    fun size(seedLength: Int, n: Long): Long {
        return seedLength + n * (n + 1) / 2
    }

    fun part2(input: List<String>): String {
        val seed = input[0].removePrefix("Seed: ")
        val start = input[1].removePrefix("Password start: ").toLong() + 100000000000000L
        val length = input[2].removePrefix("Password length: ").toInt()

        var firstStep = 1L
        while (size(seed.length, firstStep) < start) {
            firstStep++
        }

        var lastStep = firstStep
        while (size(seed.length, lastStep) < start - 1 + length) {
            lastStep++
        }

        val lastStartIndex = lastStep - 1
        val lastLengthIndex = lastStep
        val requiredLength = lastStartIndex + lastLengthIndex

        var extendedSeed = seed
        var startIndex = 0
        var lengthIndex = 1

        while (extendedSeed.length < requiredLength) {
            val substring = extendedSeed.substring(startIndex, startIndex + lengthIndex)

            extendedSeed += substring.reversed()

            startIndex++
            lengthIndex++
        }

        var step = firstStep
        var password = ""

        repeat(length) { offset ->
            val index = start - 1 + offset

            while (size(seed.length, step) <= index) {
                step++
            }

            val previousLength = size(seed.length, step - 1)
            val position = index - previousLength

            val sourceStart = step - 1
            val sourceLength = step
            val sourceEnd = sourceStart + sourceLength - 1

            val sourceIndex = sourceEnd - position

            password += extendedSeed[sourceIndex.toInt()]
        }

        return password
    }

    val input = Path("src/Day08/Day08.txt").readText().trim().lines()
    part2(input).println()
}
