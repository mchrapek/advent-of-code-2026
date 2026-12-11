package Day07

import println
import kotlin.collections.toCharArray
import kotlin.io.path.Path
import kotlin.io.path.readText

fun main() {
    fun resolvePoint(name: String, locations: Map<String, String>): Point {
        val rule = locations.getValue(name)

        return when {
            rule.startsWith("at ") -> {
                val (x, y) = rule.removePrefix("at ").split(",").map { it.toInt() }

                Point(x, y)
            }

            rule.startsWith("between ") -> {
                val (a, b) = rule.removePrefix("between ").split(" and ")

                val p1 = resolvePoint(a, locations)
                val p2 = resolvePoint(b, locations)

                Point((p1.x + p2.x) / 2, (p1.y + p2.y) / 2)
            }

            else -> {
                val (offset, from) = rule.split(" from ")
                val (a, b) = offset.split(",").map { it.toInt() }

                val p = resolvePoint(from, locations)

                Point(p.x + a, p.y + b)
            }
        }
    }

    fun part1(input: List<String>): String {
        val locations = input.associate {
            val (name, rule) = it.trim().split(" is ", limit = 2)
            name to rule
        }

        val point = resolvePoint("SHOVEL", locations)

        return "${point.x},${point.y}"
    }

    val input = Path("src/Day07/Day07.txt").readText().trim().lines()
    part1(input).println()
}

