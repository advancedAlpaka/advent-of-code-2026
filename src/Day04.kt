import kotlin.math.max

fun main() {
    fun getMinPeriod(code: String): Int {
        for(len in 1..<code.length) {
            var allGood = true
            for(indInPeriod in 0..<len) {
                var ind = indInPeriod
                var firstMetChar: Char? = null
                while (ind < code.length) {
                    allGood = firstMetChar == null || code[ind] == '?' || code[ind] == firstMetChar
                    if(firstMetChar == null && code[ind] != '?')
                        firstMetChar = code[ind]
                    ind += len
                    if(!allGood) break
                }
                if(!allGood) break
            }
            if(allGood) return len
        }
        return code.length
    }

    fun part1(input: List<String>): Int {
        var res = 0
        for(s in input) {
            res += max(1, getMinPeriod(s))
        }
        return res
    }

    val testInput = readInput("Day04_test")
    val input = readInput("Day04")

//    check(part1(testInput) == 16)
    check(getMinPeriod(testInput.joinToString("")) == 16)

    part1(input).println()
    getMinPeriod(input.joinToString("")).println()
}
