package se.johannalynn.adventofcode.y2024

import se.johannalynn.adventofcode.y2024.Day.start
import java.util.*
import kotlin.collections.LinkedHashSet
import kotlin.math.abs
import kotlin.math.pow

object Day16 {

    @JvmStatic
    fun main(args: Array<String>) {
        val scanner = start(16, true)

        star1(scanner)
        // star2(scanner)
    }

    private fun star1(scanner: Scanner) {

        var row = 0
        val maze = mutableMapOf<Pair<Int, Int>, Tile>()
        var S = Pair(-1, -1)
        var E = Pair(-1, -1)
        while (scanner.hasNextLine()) {
            scanner.nextLine().split("").filter { it.isNotBlank() }.forEachIndexed { col, s ->
                if (s == "S") {
                    S = Pair(row, col)
                }
                if (s == "E") {
                    E = Pair(row, col)
                }
                if (s != "#") {
                    maze[Pair(row, col)] = Tile(s)
                }
            }
            row++
        }
        val startTile = maze[S]!!
        startTile.visited = true
        visit(maze, S)

        maze.forEach {
            println(it)
        }
    }

    private fun visit(maze: MutableMap<Pair<Int, Int>, Tile>, pos: Pair<Int, Int>) {

        val eastPos = Pair(pos.first, pos.second + 1)
        val east = maze[eastPos]
        if (east != null && !east.visited) {
            east.visited = true
            east.from = maze[pos]
            maze[pos]!!.add(east)
            visit(maze, eastPos)
        }

        val southPos = Pair(pos.first + 1, pos.second)
        val south = maze[southPos]
        if (south != null) { // TODO
            south.visited = true
            south.from = maze[pos]
            maze[pos]!!.add(south)
            visit(maze, southPos)
        }

        val westPos = Pair(pos.first, pos.second - 1)
        val west = maze[westPos]
        if (west != null) {
            west.visited = true
            west.from = maze[pos]
            maze[pos]!!.add(west)
            visit(maze, westPos)
        }

        val northPos = Pair(pos.first - 1, pos.second)
        val north = maze[northPos]
        if (north != null) {
            north.visited = true
            north.from = maze[pos]
            maze[pos]!!.add(north)
            visit(maze, northPos)
        }
    }

    data class Tile(val type: String) {
        var from: Tile? = null
        var visited = false
        var children = mutableListOf<Tile>()

        fun add(tile: Tile) {
            children.add(tile)
        }

        override fun toString(): String {
            return "$type $visited ${children.size}"
        }
    }

    private fun draw(maze: MutableMap<Pair<Int, Int>, String>) {
        val maxRow = maze.keys.maxByOrNull { it.first }!!.first
        val maxCol = maze.keys.maxByOrNull { it.second }!!.second
        for(row in 0..maxRow) {
            for (col in 0..maxCol) {
                print(maze[Pair(row, col)])
            }
            println()
        }
    }
}
