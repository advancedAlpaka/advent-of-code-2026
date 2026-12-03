fun main() {
    fun part1(input: List<String>): Int {
        var res = 0
        for ((i, row) in input.withIndex())
            for((j, cell) in input[i].withIndex()) {
                if(cell == '#') {
                    for(k in 1..<kotlin.math.min(input.size - i,row.length - j)) {
                        if(input[i+k][j] == '#' && input[i][j+k] == '#' && input[i+k][j+k] == '#')
                            res++
                    }
                }
            }
        return res
    }

    fun part2(input: List<String>): Int {
        val allCells = input.size * input[0].length
        var res = 0
        for (i in 0..<allCells) {
            val rowA = i / input[0].length
            val colA = i % input[0].length
            if(input[rowA][colA] == '#') {
                for (diffX in 0..<(input.size - rowA)) {
                    for (diffY in 1..<(input[0].length - colA)) {
                        if(input[rowA + diffX][colA + diffY] == '#'
                            && input.getOrNull(rowA + diffY)?.getOrNull(colA - diffX) == '#'
                            && input.getOrNull(rowA + diffX + diffY)?.getOrNull(colA + diffY - diffX) == '#')
                            res++
                    }
                }
            }
        }
        return res
    }

    val input = readInput("Day03")

    part1(input).println()
    part2(input).println()
}
