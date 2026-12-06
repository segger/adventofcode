package se.johannalynn.adventofcode.y2026

import se.johannalynn.adventofcode.y2026.Day.start
import java.util.*

object Day1 {

    @JvmStatic
    fun main(args: Array<String>) {
        val scanner = start(1, false)

        //star1(scanner)
        star2(scanner)
    }

    private fun star1(scanner: Scanner) {
        val containers = mutableMapOf<Int, Int>()
        while (scanner.hasNextLine()) {
            val next = scanner.nextLine()
            val id = next.toInt()
            containers[id] = containers.getOrDefault(id, 0) + 1
        }
        containers.entries.sortedByDescending { it.value }.take(3).fold(1) { acc, entry -> acc * entry.key }.let {
            println("Product of IDs: $it")
        }

    }

    private fun star2(scanner: Scanner) {
        val containers = mutableMapOf<Int, Int>()
        while (scanner.hasNextLine()) {
            val next = scanner.nextLine()
            val id = next.toInt()
            containers[id] = containers.getOrDefault(id, 0) + 1
        }
        containers.entries.sortedBy { it.value }.take(3).fold(1) { acc, entry -> acc * entry.key }.let {
            println("Product of IDs: $it")
        }
    }
}
