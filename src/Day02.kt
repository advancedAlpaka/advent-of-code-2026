fun main() {
    fun getRemainder(ch: Char): Int = when(ch) {
        'r' -> 0
        'o' -> 1
        'y' -> 2
        'g' -> 3
        'b' -> 4
        'v' -> 5
        else -> error("don't happen")
    }

    fun part1(input: String): Int {
        var res = 0
        for(ch in input) {
            val waypoint = getRemainder(ch)
            val cur = res % 6
            val distance = ((waypoint + 6 - cur) % 6).let { if (it == 0) 6 else it }
            res += distance
        }
        return res
    }

    fun part2(input: String): Int {
        val countChs = input.groupBy { it }.mapValues { it.value.size }
        var res = 0
        for(ch in "rvbgyo") {
            var countCh = countChs[ch] ?: 0
            if(countCh-- > 0) {
                val fstMove = ((getRemainder(ch) + 6 - res % 6) % 6)
                    .let { if (it == 0) 6 else it }
                res += fstMove + countCh * 6
            }
        }
        return res
    }

    val input = readInput("Day02")

    check(part1("obbvb") == 16)
    check(part1("roygbv") == 11)
    check(part1("vbgyor") == 30)
    check(part1("vvvvvv") == 35)

    check(part2("rybryb") == 32)
    check(part2("vrvbvg") == 33)
    check(part2("groovyyoyo") == 55)
    check(part2("roygbvroygbvroygbv") == 103)

    part1(input[0]).println()
    part2(input[0]).println()
}
