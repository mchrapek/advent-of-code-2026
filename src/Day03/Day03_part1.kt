package Day03

import println
import kotlin.collections.toCharArray
import kotlin.io.path.Path
import kotlin.io.path.readText

fun main() {
    fun part1(input: List<String>): Int {
        val arrays: Array<Array<Char>> = input
            .map { it.toList().toTypedArray() }
            .toTypedArray()

        var count = 0

        for (i in arrays.indices) {
            for (j in arrays[i].indices) {

                val element = arrays[i][j]
                if (element == '#') {
                    for (k in 1 until minOf(arrays.size - i, arrays[i].size - j)) {
                        val e1 = arrays[i + k][j]
                        val e2 = arrays[i][j + k]
                        val e3 = arrays[i + k][j + k]

                        if (e1 == '#' && e2 == '#' && e3 == '#') {
                            count++
                        }
                    }
                }

            }
        }

        return count
    }

    val input = Path("src/Day03/Day03.txt").readText().trim().lines()
    part1(input).println()
}
