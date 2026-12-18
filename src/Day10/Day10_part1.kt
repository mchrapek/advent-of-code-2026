package Day10

import println
import kotlin.io.path.Path
import kotlin.io.path.readText

fun main() {
    val directions = listOf(
        Pair(-1, 0),
        Pair(1, 0),
        Pair(0, -1),
        Pair(0, 1)
    )

    fun calculateDistance(grid: List<String>, startRow: Int, startColumn: Int): Int {
        val queue = ArrayDeque<Triple<Int, Int, Int>>()
        val visited = mutableSetOf<Pair<Int, Int>>()

        queue.addLast(Triple(startRow, startColumn, 0))
        visited.add(Pair(startRow, startColumn))

        while (queue.isNotEmpty()) {
            val (row, column, distance) = queue.removeFirst()

            if (grid[row][column] == 'S') {
                return distance
            }

            for ((dirRow, dirColumn) in directions) {
                val checkRow = row + dirRow
                val checkColumn = column + dirColumn

                if (
                    checkRow in grid.indices &&
                    checkColumn in grid[checkRow].indices &&
                    grid[checkRow][checkColumn] != '#' &&
                    visited.add(Pair(checkRow, checkColumn))
                ) {
                    queue.addLast(Triple(checkRow, checkColumn, distance + 1))
                }
            }
        }

        return 0
    }

    fun part1(input: List<String>): Long {
        val grids = input.joinToString("\n")
            .split("\n\n")
            .map { it.lines() }

        var result = 1L

        for (grid in grids) {
            var sum = 0

            for (row in grid.indices) {
                for (column in grid[row].indices) {
                    if (grid[row][column] == '@') {
                        sum += calculateDistance(grid, row, column)
                    }
                }
            }

            result *= sum
        }

        return result
    }

    val input = Path("src/Day10/Day10.txt").readText().trim().lines()
    part1(input).println()
}
