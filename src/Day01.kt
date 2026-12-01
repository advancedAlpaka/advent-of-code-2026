fun main() {
    fun part1(input: List<String>): Int {
        val arr = IntArray(1000)
        for (n in input)
            arr[n.toInt()]++

        var max1 = IndexedValue(0, 0)
        var max2 = IndexedValue(0, 0)
        var max3 = IndexedValue(0, 0)
        for(numCount in arr.withIndex()) {
            if(max1.value <= numCount.value) {
                max3 = max2
                max2 = max1
                max1 = numCount
            } else if(max2.value <= numCount.value) {
                max3 = max2
                max2 = numCount
            } else if(max3.value <= numCount.value) {
                max3 = numCount
            }
        }
        return max1.index * max2.index * max3.index
    }

    fun part2(input: List<String>): Int {
        val arr = IntArray(1000)
        for (n in input)
            arr[n.toInt()]++

        var min1 = IndexedValue(0, Int.MAX_VALUE)
        var min2 = IndexedValue(0, Int.MAX_VALUE)
        var min3 = IndexedValue(0, Int.MAX_VALUE)
        for(numCount in arr.withIndex()) {
            if(numCount.value != 0){
                if (numCount.value <= min1.value) {
                    min3 = min2
                    min2 = min1
                    min1 = numCount
                } else if (numCount.value <= min2.value) {
                    min3 = min2
                    min2 = numCount
                } else if (numCount.value <= min3.value) {
                    min3 = numCount
                }
            }
        }
        return min1.index * min2.index * min3.index
    }

    val testInput = readInput("Day01_test")
    val input = readInput("Day01")

    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    part1(input).println()
    part2(input).println()
}
