package first_phase.two_sum.takeuforward

import first_phase.sliding_windows.largestSum



fun main(args: Array<String>) {
    val list = listOf(1, 4, 2, 10, 23, 3, 1, 7, 20, 5, 30, 1, 0)
//    val theArray = listOf(5, 2, -1, 0, 3)
//    val theArray = listOf(5, 7, 1, 4, 3, 6, 2, 9, 2)
//    val list = listOf<Int>(1, 3, 5, -7, 6, -3)
//    val list = listOf(1, 6, 2, 10, 3)
//    var target = 0
    val target = 28

    val result = findTwoSum(list, target)
    println("  The target is:  $target  and the indices are:  ${result.first}  and  ${result.second}")
}

fun findTwoSum(list: List<Int>, target: Int): Pair<Int, Int> {

    for (i in 0..<list.lastIndex) {
        for (j in i+1 .. list.lastIndex) {

            val sum = list[i] + list[j]
            if (sum == target) {
                return Pair(i, j)
            }
        }
    }


    return Pair(0, 0)
}