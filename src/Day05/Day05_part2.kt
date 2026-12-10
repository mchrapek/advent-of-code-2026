package Day05

import println
import kotlin.collections.toCharArray
import kotlin.io.path.Path
import kotlin.io.path.readText

fun main() {
    fun apply(number: Int, button: String): Int {
        return when {
            button.startsWith("*") -> {
                number * button.drop(1).toInt()
            }

            button.startsWith("/") -> {
                number / button.drop(1).toInt()
            }

            button.contains("->") -> {
                val (a, b) = button.split("->")
                number.toString().replace(a, b).toInt()
            }

            button == "oct" -> {
                number.toString(8).toInt()
            }

            button == "bksp" -> {
                number.toString().dropLast(1).toIntOrNull() ?: 0
            }

            else -> {
                (number.toString() + button).toInt()
            }
        }
    }

    fun part2(input: String): Int {
        val buttons = input
            .split(Regex("\\s+"))
            .map { it.removeSurrounding("[", "]") }

        val numbers = mutableSetOf(0)

        repeat(input.length) {
            val newNumbers = mutableSetOf<Int>()

            for (number in numbers) {
                for (button in buttons) {
                    val result = apply(number, button)
                    if (result.toString().length < 5) {
                        newNumbers.add(result)
                    }
                }
            }

            numbers.addAll(newNumbers)
        }

        return numbers.reduce(Int::plus)
    }

    val input = Path("src/Day05/Day05.txt").readText().trim()
    part2(input).println()
}

