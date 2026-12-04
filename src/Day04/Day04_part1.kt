package Day04

import println
import kotlin.collections.toCharArray
import kotlin.io.path.Path
import kotlin.io.path.readText

fun main() {
    fun part1(input: List<String>): Int {
        var steps = 0

        for (barcode in input) {
            val length = barcode.length

            for (numberOfGroups in 1..length) {
                val groups = arrayOfNulls<Char>(numberOfGroups)
                var valid = true

                for (index in barcode.indices) {
                    if (barcode[index] == '?') {
                        continue
                    }

                    val groupIndex = index % numberOfGroups

                    if (groups[groupIndex] == null) {
                        groups[groupIndex] = barcode[index]
                    } else if (groups[groupIndex] != barcode[index]) {
                        valid = false
                        break
                    }
                }

                if (valid) {
                    steps += numberOfGroups
                    break
                }
            }
        }

        return steps
    }

    val input = Path("src/Day04/Day04.txt").readText().trim().lines()
    part1(input).println()
}
