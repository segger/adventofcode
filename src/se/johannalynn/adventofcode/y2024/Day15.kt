package se.johannalynn.adventofcode.y2024

import se.johannalynn.adventofcode.y2024.Day.start
import java.util.*

object Day15 {

    @JvmStatic
    fun main(args: Array<String>) {
        val scanner = start(15, false)

        // star1(scanner)
        star2(scanner)
    }

    private fun star1(scanner: Scanner) {

        var start = Pair(-1, -1)
        var row = 0
        val warehouse = mutableMapOf<Pair<Int, Int>, String>()
        val instructions = StringBuffer()
        while (scanner.hasNextLine()) {
            val next = scanner.nextLine()
            if (next.startsWith("#")) {
                next.split("").filter { it.isNotBlank() }.forEachIndexed { col, s ->
                    if (s == "@") {
                        warehouse[Pair(row, col)] = "."
                        start = Pair(row, col)
                    } else {
                        warehouse[Pair(row, col)] = s
                    }
                }
                row++
            } else {
                if (next.isNotBlank()) {
                    instructions.append(next)
                }
            }
        }

        val maxRow = row - 1
        val maxCol = warehouse.keys.maxByOrNull { it.first }!!.first

        var pos = start
        // draw(warehouse, pos, maxRow, maxCol, '?')
        for (inst in instructions) {
            val go = when (inst) {
                '<' -> Pair(Direction.LEFT, Pair(pos.first, pos.second - 1))
                '>' -> Pair(Direction.RIGHT, Pair(pos.first, pos.second + 1))
                '^' -> Pair(Direction.UP, Pair(pos.first - 1, pos.second))
                'v' -> Pair(Direction.DOWN, Pair(pos.first + 1, pos.second))
                else -> {
                    throw Exception("Unknown instruction $inst")
                }
            }
            when (warehouse[go.second]) {
                "." -> {
                    pos = go.second
                }
                "O" -> {
                    // println("push")
                    if (push(warehouse, go)) {
                        pos = go.second
                    }
                }
                else -> { } // continue instructions
            }

        }
        // draw(warehouse, pos, maxRow, maxCol, '?')
        val sum = warehouse.filter { it.value == "O" }.map { it.key.first * 100 + it.key.second }.sum()
        println(sum)
    }

    private fun draw(warehouse: MutableMap<Pair<Int, Int>, String>, pos: Pair<Int, Int>, maxRow: Int, maxCol: Int, inst: Char) {
        println("Move $inst")
        for(row in 0..maxRow) {
            for (col in 0..maxCol) {
                if (Pair(row, col) == pos) {
                    print("@")
                } else {
                    print(warehouse[Pair(row, col)])
                }
            }
            println()
        }
    }

    private fun push(warehouse: MutableMap<Pair<Int, Int>, String>, go: Pair<Direction, Pair<Int, Int>>): Boolean {
        val pushTo = when (go.first) {
            Direction.DOWN -> Pair(go.second.first + 1, go.second.second)
            Direction.UP -> Pair(go.second.first - 1, go.second.second)
            Direction.LEFT -> Pair(go.second.first, go.second.second - 1)
            Direction.RIGHT -> Pair(go.second.first, go.second.second + 1)
        }
        var pushed = false
        when(warehouse[pushTo]) {
            "." -> {
                warehouse[go.second] = "."
                warehouse[pushTo] = "O"
                pushed = true
            }
            "O" -> {
                if (push(warehouse, Pair(go.first, pushTo))) {
                    warehouse[go.second] = "."
                    warehouse[pushTo] = "O"
                    pushed = true
                }
            }
            else -> {
                pushed = false
            }
        }
        return pushed
    }

    enum class Direction {
        LEFT, RIGHT, UP, DOWN
    }

    private fun makeItWide(warehouse: MutableMap<Pair<Int, Int>, String>): MutableMap<Pair<Int, Int>, String> {
        val warehouse2 = mutableMapOf<Pair<Int, Int>, String>()
        warehouse.forEach {
            val original = Pair(it.key.first, it.key.second * 2)
            val wide = Pair(original.first, original.second + 1)

            when(it.value) {
                "." -> {
                    warehouse2[original] = "."
                    warehouse2[wide] = "."
                }
                "#" -> {
                    warehouse2[original] = "#"
                    warehouse2[wide] = "#"
                }
                "@" -> {
                    warehouse2[original] = "@"
                    warehouse2[wide] = "."
                }
                "O" -> {
                    warehouse2[original] = "["
                    warehouse2[wide] = "]"
                }
            }
        }
        return warehouse2
    }

    private fun star2(scanner: Scanner) {

        // var start = Pair(-1, -1)
        var row = 0
        val warehouse = mutableMapOf<Pair<Int, Int>, String>()
        val instructions = StringBuffer()
        while (scanner.hasNextLine()) {
            val next = scanner.nextLine()
            if (next.startsWith("#")) {
                next.split("").filter { it.isNotBlank() }.forEachIndexed { col, s ->
                    warehouse[Pair(row, col)] = s
                }
                row++
            } else {
                if (next.isNotBlank()) {
                    instructions.append(next)
                }
            }
        }

        val warehouse2 = makeItWide(warehouse)
        val start = warehouse2.filter { it.value == "@" }.keys.first()
        warehouse2[start] = "."
        // draw2(warehouse2, start)

        var pos = start
        for (inst in instructions) {
            val go = when (inst) {
                '<' -> Pair(Direction.LEFT, Pair(pos.first, pos.second - 1))
                '>' -> Pair(Direction.RIGHT, Pair(pos.first, pos.second + 1))
                '^' -> Pair(Direction.UP, Pair(pos.first - 1, pos.second))
                'v' -> Pair(Direction.DOWN, Pair(pos.first + 1, pos.second))
                else -> {
                    throw Exception("Unknown instruction $inst")
                }
            }
            when (warehouse2[go.second]) {
                "." -> {
                    pos = go.second
                }
                "[","]" -> {
                    // println("push")
                    if (push2(warehouse2, go)) {
                        pos = go.second
                    }
                }
                else -> { } // continue instructions
            }
            // println("Move $inst")
            // draw2(warehouse2, pos)
        }
        //draw2(warehouse2, pos)
        val sum = warehouse2.filter { it.value == "[" }.map { it.key.first * 100 + it.key.second }.sum()
        println(sum)
    }

    private fun push2(warehouse: MutableMap<Pair<Int, Int>, String>, go: Pair<Direction, Pair<Int, Int>>): Boolean {
        when (go.first) {
            Direction.LEFT -> return pushLeft(warehouse, go.second)
            Direction.RIGHT -> return pushRight(warehouse, go.second)
            Direction.DOWN -> {
                val goPair = if (warehouse[go.second] == "[") {
                    Pair(go.second.first, go.second.second + 1)
                } else {
                    Pair(go.second.first, go.second.second - 1)
                }
                return pushDownLayer(warehouse, warehouse.filter { it.key == go.second || it.key == goPair })
            }
            Direction.UP -> {
                val goPair = if (warehouse[go.second] == "[") {
                    Pair(go.second.first, go.second.second + 1)
                } else {
                    Pair(go.second.first, go.second.second - 1)
                }
                return pushUpLayer(warehouse, warehouse.filter { it.key == go.second || it.key == goPair })
            }
        }
    }

    private fun pushLeft(warehouse: MutableMap<Pair<Int, Int>, String>, go: Pair<Int, Int>): Boolean {
        val pushTo = Pair(go.first, go.second - 2)
        var pushed = false
        when(warehouse[pushTo]) {
            "." -> {
                warehouse[go] = "."
                warehouse[pushTo] = "["
                warehouse[Pair(go.first, go.second - 1)] = "]"
                pushed = true
            }
            "[", "]" -> {
                if (pushLeft(warehouse, pushTo)) {
                    warehouse[go] = "."
                    warehouse[pushTo] = "["
                    warehouse[Pair(go.first, go.second - 1)] = "]"
                    pushed = true
                }
            }
            else -> {
                pushed = false
            }
        }
        return pushed
    }

    private fun pushRight(warehouse: MutableMap<Pair<Int, Int>, String>, go: Pair<Int, Int>): Boolean {
        val pushTo = Pair(go.first, go.second + 2)
        var pushed = false
        when(warehouse[pushTo]) {
            "." -> {
                warehouse[go] = "."
                warehouse[pushTo] = "]"
                warehouse[Pair(go.first, go.second + 1)] = "["
                pushed = true
            }
            "[", "]" -> {
                if (pushRight(warehouse, pushTo)) {
                    warehouse[go] = "."
                    warehouse[pushTo] = "]"
                    warehouse[Pair(go.first, go.second + 1)] = "["
                    pushed = true
                }
            }
            else -> {
                pushed = false
            }
        }
        return pushed
    }

    private fun pushUpLayer(warehouse: MutableMap<Pair<Int, Int>, String>, layer: Map<Pair<Int, Int>, String>): Boolean {
        var pushed = false
        val topLayerRow = layer.keys.minByOrNull { it.first }!!.first
        val nextRow = warehouse.filter { it.key.first == topLayerRow - 1 }
        val onTopOf = nextRow.filter { it.key.second in layer.keys.filter { it.first == topLayerRow }.map { it.second } }

        val empty = onTopOf.filter { it.value == "." }
        if (onTopOf.size == empty.size) {
            layer.forEach { t, u ->
                warehouse[Pair(t.first - 1, t.second)] = u
                warehouse[t] = "."
            }
            // draw2(warehouse)
            pushed = true
        } else if (onTopOf.containsValue("#")) {
            pushed = false
        } else {
            val nextLayer = onTopOf.filter { it.value != "." }.toMutableMap()
            val boxes = onTopOf.filter { it.value != "." }
            boxes.forEach {
                if (it.value == "[") {
                    nextLayer[Pair(it.key.first, it.key.second)] = "["
                    nextLayer[Pair(it.key.first, it.key.second + 1)] = "]"
                } else if (it.value == "]") {
                    nextLayer[Pair(it.key.first, it.key.second - 1)] = "["
                    nextLayer[Pair(it.key.first, it.key.second)] = "]"
                }
            }
            val allLayers = nextLayer + layer
            if(pushUpLayer(warehouse, allLayers)) {
                allLayers.forEach { t, u ->
                    warehouse[Pair(t.first - 1, t.second)] = u
                    warehouse[t] = "."
                }
                pushed = true
            }
        }
        return pushed
    }

    private fun pushDownLayer(warehouse: MutableMap<Pair<Int, Int>, String>, layer: Map<Pair<Int, Int>, String>): Boolean {
        var pushed = false
        val bottomLayerRow = layer.keys.maxByOrNull { it.first }!!.first
        val nextRow = warehouse.filter { it.key.first == bottomLayerRow + 1 }
        val belowOf = nextRow.filter { it.key.second in layer.keys.filter { it.first == bottomLayerRow }.map { it.second } }

        val empty = belowOf.filter { it.value == "." }
        if (belowOf.size == empty.size) {
            layer.forEach { t, u ->
                warehouse[Pair(t.first + 1, t.second)] = u
                warehouse[t] = "."
            }
            // draw2(warehouse)
            pushed = true
        } else if (belowOf.containsValue("#")) {
            pushed = false
        } else {
            val nextLayer = belowOf.filter { it.value != "." }.toMutableMap()
            val boxes = belowOf.filter { it.value != "." }
            boxes.forEach {
                if (it.value == "[") {
                    nextLayer[Pair(it.key.first, it.key.second)] = "["
                    nextLayer[Pair(it.key.first, it.key.second + 1)] = "]"
                } else if (it.value == "]") {
                    nextLayer[Pair(it.key.first, it.key.second - 1)] = "["
                    nextLayer[Pair(it.key.first, it.key.second)] = "]"
                }
            }
            val allLayers = nextLayer + layer
            if(pushDownLayer(warehouse, allLayers)) {
                allLayers.forEach { t, u ->
                    warehouse[Pair(t.first + 1, t.second)] = u
                    warehouse[t] = "."
                }
                pushed = true
            }
        }
        return pushed
    }

    private fun draw2(warehouse: MutableMap<Pair<Int, Int>, String>, pos: Pair<Int, Int>) {
        val maxRow = warehouse.keys.maxByOrNull { it.first }!!.first
        val maxCol = warehouse.keys.maxByOrNull { it.second }!!.second
        for(row in 0..maxRow) {
            for (col in 0..maxCol) {
                if (Pair(row, col) == pos) {
                    print("@")
                } else {
                    print(warehouse[Pair(row, col)])
                }
            }
            println()
        }
    }
}
