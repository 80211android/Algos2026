package first_phase.sliding_windows

fun main(args: Array<String>) {
    val theArray = listOf(1, 4, 2, 10, 23, 3, 1, 7, 20, 5, 30, 1, 0)
//    val theArray = listOf(5, 2, -1, 0, 3)
//    val theArray = listOf(5, 7, 1, 4, 3, 6, 2, 9, 2)

    val windowSize = 4
    val result = largestSum(theArray, windowSize)
    println(" #Implementation  The largest sum is $result ")

}
 //  window [1, 4, 2, 10]
fun largestSum(list: List<Int>, windowSize: Int): Int {

    var windowSum = 0
     var largestSum = 0

    for (i in 0 until windowSize) {
        windowSum += list[i]
    }

     largestSum = windowSum

    for (i in windowSize until list.size) {
        windowSum = (windowSum + list[i]) - list[i - windowSize]

        if (windowSum > largestSum) {
            largestSum = windowSum
        }
    }

    return largestSum
}