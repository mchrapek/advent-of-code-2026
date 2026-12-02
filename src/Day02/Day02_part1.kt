package Day02

import println
import kotlin.io.path.Path
import kotlin.io.path.readText

fun main() {
    fun part1(input: String): Int {
        val pattern = "roygbv"
        var currentIndex = 0;
        var sumOfSteps = 0;

        for (i in input) {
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
    part1(input).println()
}
