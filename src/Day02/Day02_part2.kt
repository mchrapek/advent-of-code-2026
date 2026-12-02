package Day02

import println
import kotlin.io.path.Path
import kotlin.io.path.readText

fun main() {
    fun part2(input: String): Int {
        val pattern = "roygbv"

        val startLetter = 'r'
        var path = ""

        val counts = input.groupingBy { it }.eachCount()
        path += startLetter.toString().repeat(counts[startLetter] ?: 0)
        path += pattern.slice(1..<pattern.length)
            .reversed()
            .toList()
            .joinToString("") {
                it.toString().repeat(counts[it] ?: 0)
            }

        var currentIndex = 0;
        var sumOfSteps = 0;

        for (i in path) {
            val patternSlicedLeft = pattern.slice(0..currentIndex)
            val patternSlicedRight = pattern.slice(currentIndex + 1..<pattern.length)

            val indexOfRight = patternSlicedRight.indexOf(i)
            if (indexOfRight != -1) {
                currentIndex += indexOfRight + 1
                sumOfSteps += indexOfRight + 1
            } else {
                val indexOfLeft = patternSlicedLeft.indexOf(i)
                currentIndex = indexOfLeft
                sumOfSteps += indexOfLeft + 1 + patternSlicedRight.length
            }
        }

        return sumOfSteps
    }

    val input = Path("src/Day02/Day02.txt").readText().trim()
    part2(input).println()
}
