package Day06

import println
import kotlin.collections.toCharArray
import kotlin.io.path.Path
import kotlin.io.path.readText
import kotlin.math.abs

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

    fun distanceFromPoint(x1: Int, y1: Int, x2: Int, y2: Int): Int {
        return abs(x1 - x2) + abs(y1 - y2)
    }

    fun findCandidates(
        id: Int,
        distances1: Map<Int, Int>,
        distances2: Map<Int, Int>,
        distances3: Map<Int, Int>
    ): List<Pair<Int, Int>> {
        val d1 = distances1.getValue(id)
        val d2 = distances2.getValue(id)
        val d3 = distances3.getValue(id)

        val candidates = mutableListOf<Pair<Int, Int>>()

        for (x in (47 - d1)..(47 + d1)) {
            for (y in (30 - d1)..(30 + d1)) {

                val c1 = distanceFromPoint(47, 30, x, y)
                val c2 = distanceFromPoint(29, 59, x, y)
                val c3 = distanceFromPoint(56, 35, x, y)

                if (c1 == d1 && c2 == d2 && c3 == d3) {
                    candidates.add(x to y)
                }
            }
        }

        return candidates
    }

    fun part2(input: List<String>): String {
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

        val distances1 = distance(1, numberOfConnections)
        val distances2 = distance(2, numberOfConnections)
        val distances3 = distance(3, numberOfConnections)

        var candidates = findCandidates(2026, distances1, distances2, distances3)

        for (id in numberOfConnections.keys) {
            if (id in setOf(1, 2, 3, 2026)) continue

            val positions = findCandidates(id, distances1, distances2, distances3)

            if (positions.size == 1) {
                val (px, py) = positions.single()
                val d = distance(id, numberOfConnections).getValue(2026)

                candidates = candidates.filter { (x, y) ->
                    distanceFromPoint(px, py, x, y) == d
                }

                if (candidates.size == 1) {
                    break
                }
            }
        }

        return candidates.single().toString()
    }

    val input = Path("src/Day06/Day06.txt").readText().trim().lines()
    part2(input).println()
}

