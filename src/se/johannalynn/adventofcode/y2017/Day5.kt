package se.johannalynn.adventofcode.y2017

import se.johannalynn.adventofcode.y2017.Day.start
import java.util.*

object Day5 {

    @JvmStatic
    fun main(args: Array<String>) {
        val scanner = start(5, false)

        // star1(scanner)
        star2(scanner)
    }

    private fun star1(scanner: Scanner) {

        val memory = mutableListOf<Int>()
        while(scanner.hasNextLine()) {
            memory.add(scanner.nextLine().toInt())
        }
        var steps = 0
        var pos = 0
        while(pos in 0..memory.size - 1) {
            val instruction = memory[pos]
            memory[pos]++
            pos += instruction
            steps++
        }
        println("steps $steps")
    }

    private fun star2(scanner: Scanner) {

        val memory = mutableListOf<Int>()
        while(scanner.hasNextLine()) {
            memory.add(scanner.nextLine().toInt())
        }
        var steps = 0
        var pos = 0
        while(pos in 0..memory.size - 1) {
            val instruction = memory[pos]
            if (instruction >= 3) {
                memory[pos]--
            } else {
                memory[pos]++
            }
            pos += instruction
            steps++
        }
        println("steps $steps")
    }
}
