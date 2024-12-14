package se.johannalynn.adventofcode.y2017

import se.johannalynn.adventofcode.y2017.Day.start
import java.util.*

object Day6 {

    @JvmStatic
    fun main(args: Array<String>) {
        val scanner = start(6, false)

        // star1(scanner)
        star2(scanner)
    }

    private fun star1(scanner: Scanner) {
        val set = mutableSetOf<String>()
        while(scanner.hasNextLine()) {
            val line = scanner.nextLine().split("\t").filter { it.isNotBlank() }.map { it.toInt() }.toMutableList()
            set.add(line.toString())

            var cycle = 0
            var seen = false
            while (!seen) {
                val maxValue = line.reduce { max, element -> if (element > max) element else max }
                val index = line.indexOfFirst { it == maxValue}
                line[index] = 0
                var i = index+1
                for (blocks in maxValue downTo  1) {
                    line[i++ % line.size]++
                }
                if(!set.add(line.toString())) {
                    seen = true
                }
                cycle++
            }
            println("cycle $cycle")
        }
    }

    private fun star2(scanner: Scanner) {
        val set = mutableSetOf<String>()
        while(scanner.hasNextLine()) {
            val line = scanner.nextLine().split("\t").filter { it.isNotBlank() }.map { it.toInt() }.toMutableList()
            set.add(line.toString())

            var cycle = 0
            var loopFound: String? = null
            var seen = false
            while (!seen) {
                val maxValue = line.reduce { max, element -> if (element > max) element else max }
                val index = line.indexOfFirst { it == maxValue}
                line[index] = 0
                var i = index+1
                for (blocks in maxValue downTo  1) {
                    line[i++ % line.size]++
                }
                if (loopFound != null) {
                    cycle++
                }

                if (loopFound != null && loopFound == line.toString()) {
                    seen = true
                } else if(loopFound == null && !set.add(line.toString())) {
                    loopFound = line.toString()
                }
            }
            println("cycle $cycle")
        }
    }
}
