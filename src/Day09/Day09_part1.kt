package Day09

import println
import kotlin.io.path.Path
import kotlin.io.path.readText

fun main() {
    val connections = mapOf(
        '|' to setOf(Direction.UP, Direction.DOWN),
        '-' to setOf(Direction.LEFT, Direction.RIGHT),
        'F' to setOf(Direction.DOWN, Direction.RIGHT),
        '7' to setOf(Direction.DOWN, Direction.LEFT),
        'L' to setOf(Direction.UP, Direction.RIGHT),
        'J' to setOf(Direction.UP, Direction.LEFT)
    )

    val costs = mapOf(
        '|' to 2,
        '-' to 3,
        'F' to 5,
        '7' to 7,
        'L' to 11,
        'J' to 13
    )

    val directions = mapOf(
        Direction.UP to listOf(-1, 0),
        Direction.DOWN to listOf(1, 0),
        Direction.LEFT to listOf(0, -1),
        Direction.RIGHT to listOf(0, 1)
    )

    val opposites = mapOf(
        Direction.UP to Direction.DOWN,
        Direction.DOWN to Direction.UP,
        Direction.LEFT to Direction.RIGHT,
        Direction.RIGHT to Direction.LEFT
    )

    fun part1(input: List<String>): String {
        val board = input.map { it.toCharArray() }.toTypedArray()

        val numberOfRows = board.size
        val numberOfColumn = board[0].size

        var changed = false;

        do {
            changed = false

            for (r in 0 until numberOfRows) {
                for (c in 0 until numberOfColumn) {

                    if (board[r][c] != '.') continue

                    val possible = connections.filter { (_, dirs) ->
                        directions.all { (direction, offset) ->
                            val checkRow = r + offset[0]
                            val checkColumn = c + offset[1]

                            val connects = direction in dirs

                            val outOfRow = checkRow !in 0 until numberOfRows
                            val outOfColumn = checkColumn !in 0 until numberOfColumn

                            if (outOfRow || outOfColumn) {
                                !connects
                            } else {
                                val neighbor = board[checkRow][checkColumn]
                                when (neighbor) {
                                    '#' -> !connects
                                    '.' -> true
                                    else -> {
                                        val nConnects = opposites[direction]!! in connections[neighbor]!!
                                        connects == nConnects
                                    }
                                }
                            }
                        }
                    }

                    if (possible.size == 1) {
                        board[r][c] = possible.keys.first()
                        changed = true
                    }
                }
            }
        } while (changed)

        var total = 0L

        for (r in 0 until numberOfRows) {
            for (c in 0 until numberOfColumn) {
                val cost = costs[board[r][c]] ?: continue
                val position = 1L + r + 1000L * c

                total += cost * position
            }
        }

        return total.toString()
    }

    val input = Path("src/Day09/Day09.txt").readText().trim().lines()
    part1(input).println()
}
