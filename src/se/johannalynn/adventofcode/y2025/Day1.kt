package se.johannalynn.adventofcode.y2025

import se.johannalynn.adventofcode.y2025.Day.start
import java.util.*

object Day1 {

    @JvmStatic
    fun main(args: Array<String>) {
        val scanner = start(1, false)

        // star1(scanner)
        star2(scanner)
    }

    private fun star1(scanner: Scanner) {
        val size = 100
        var pos = 50
        var counter = 0
        while (scanner.hasNextLine()) {
            val next = scanner.nextLine()
            val direction = next.take(1)
            val steps = next.substring(1).toInt()

            if (direction == "L") {
                pos = pos.minus(steps).mod(size)
            } else if (direction == "R") {
                pos = pos.plus(steps).mod(size)
            }
            if (pos == 0) {
                counter++
            }
        }
        println("counter: $counter")
    }

    private fun star2(scanner: Scanner) {
        val size = 100
        var pos = 50
        var counter = 0
        while (scanner.hasNextLine()) {
            val next = scanner.nextLine()
            val direction = next.take(1)
            var steps = next.substring(1).toInt()

            while (steps > 0) {
                if (direction == "L") {
                    pos--
                } else if (direction == "R") {
                    pos++
                }
                pos = pos.mod(size)
                if (pos == 0) {
                    counter++
                }
                steps--
            }
        }
        println("counter: $counter")
    }
}
