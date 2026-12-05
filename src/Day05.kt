fun main() {
    fun getOp(op: String): (Int) -> Int {
        return when(val normalized = op.dropLast(1).drop(1)) {
            "bksp" -> { num: Int -> num.toString().dropLast(1).toIntOrNull() ?: 0 }
            "oct" -> { num: Int -> num.toString(8).toInt().let { if (it > 9999) num else it } }
            else -> {
                if(normalized[0] == '*') {
                    val mul = normalized.drop(1).toInt()!!
                    { num: Int -> (num * mul).let { if (it > 9999) num else it } }
                } else if (normalized[0] == '/') {
                    val div = normalized.drop(1).toInt()!!
                    { num: Int -> num / div }
                } else if (normalized.contains("->")) {
                    val ab = normalized.split("->").map { it[0]!! };
                    { num: Int -> num.toString().map { if (ab[0] == it) ab[1] else it }.joinToString("").toInt() }
                } else {
                    val snum = normalized.toInt()!!
                    { num: Int -> if (num == 0) snum else (num.toString() + snum.toString()).toInt().let { if (it > 9999) num else it } }
                }
            }
        }
    }

    fun part1(opDescriptions: List<String>): Int {
        val layer = List(4) { mutableListOf(0) }
        val ops = opDescriptions.map { getOp(it) }

        for(i in 1..3)
            for (num in layer[i-1])
                for (op in ops)
                    layer[i] += op(num)

        return layer.flatten().toSet().sum()
    }

    fun part2(opDescriptions: List<String>): Int {
        val q = ArrayDeque(listOf(0))
        val ops = opDescriptions.map { getOp(it) }
        val allNums = HashSet<Int>()

        while (q.isNotEmpty()) {
            val num = q.removeFirst()
            for (op in ops) {
                val res = op(num)
                if (allNums.add(res))
                    q += res
            }
        }
        return allNums.sum()
    }

    val testInput = "[9] [*9] [/2] [1->9] [oct] [bksp]".split(" ")
    val input = "[bksp] [0->3] [*6] [7] [oct] [*8] [1] [1->9] [/2]".split(" ")

    check(part1(testInput) == 4268)
    part1(input).println()

    check(part2(testInput) == 35332647)
    part2(input).println()

}
