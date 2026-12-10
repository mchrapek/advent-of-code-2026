package Day06

import println
import kotlin.collections.toCharArray
import kotlin.io.path.Path
import kotlin.io.path.readText

fun main() {
    fun distance(start: Int, numberOfConnections: Map<Int, Set<Int>>): Map<Int, Int> {
        val distances = mutableMapOf(start to 0)
        var current = setOf(start)
        var distance = 0

        while (current.isNotEmpty()) {
            distance++

            current = current.flatMap { numberOfConnections.getValue(it) }
                .filter { it !in distances }
                .toSet()

            current.forEach {
                distances[it] = distance
            }
        }

        return distances
    }

    fun part1(input: List<String>): Int {
        val numberOfConnections = mutableMapOf<Int, MutableSet<Int>>()

        for (line in input) {
            val (left, right) = line.split("-")
            val id = left.toInt()
            val connections = right.split(",").map { it.toInt() }

            numberOfConnections.getOrPut(id) { mutableSetOf() }
                .addAll(connections)

            connections.forEach { connection ->
                numberOfConnections.getOrPut(connection) { mutableSetOf() }.add(id)
            }
        }

        val corners = numberOfConnections.filterValues { it.size == 2 }.keys

        val distances = corners.map { distance(it, numberOfConnections) }

        return numberOfConnections.keys.single { id ->
            val cornerDistances = distances.map { it.getValue(id) }
            val uniqueDistances = cornerDistances.distinct()

            uniqueDistances.size == 1
        }
    }

    val input = Path("src/Day06/Day06.txt").readText().trim().lines()
    part1(input).println()
}

