package first_phase.bubble_sorting_alpha

fun main() {

//    val myLetters = listOf<Char>('q', 'w', 'e', 'r', 't', 'y', 'u', 'i', 'o', 'p', 'a', 's', 'd', 'f', 'g', 'h', 'j', 'k', 'l', 'z', 'x', 'c', 'v', 'b', 'n', 'm')

    val myLetters = listOf('t', 'c', 'z', 'B', 'Z', 'a', 'S', 's', 'T', 'r')

    println(myLetters)

    val sortedLetters = bubbleSortByAnhtropic(myLetters)
    println(sortedLetters)

    val result = myBubbleSort(myLetters)
    println(" The result is: \n$result ")
}

fun myBubbleSort(inputList: List<Char>): List<Char> {

    val charList = inputList.toMutableList()
    var current = 0;
    val end = charList.size-1;
    var counter = 0

    while (current < end) {
        counter++
        if (charList[current].uppercaseChar() > charList[current + 1].uppercaseChar()) {
            val holder = charList[current + 1]
            charList[current + 1] = charList[current]
            charList[current] = holder
            current = 0
        } else {
            current++
        }
    }

    println(" MY own counter is : $counter  ")

    return charList
}
















//val myLetters = listOf('t', 'c', 'z', 'B', 'Z', 'a', 'S', 's', 'T', 'r')
fun bubbleSortByAnhtropic(letters: List<Char>): List<Char> {
    val result = letters.toMutableList()
    val n = result.size
    var counter = 0

    for (i in 0 until n - 1) {
        var swapped = false

        for (j in 0 until n - 1 - i) {
            counter++

            println("Current:  ${result[j]}     ${result[j + 1]}   and i = $i ")
            if (result[j].uppercaseChar() > result[j + 1].uppercaseChar()) {
                val temp = result[j]
                result[j] = result[j + 1]
                result[j + 1] = temp
                swapped = true
            }
        }
        if (!swapped) break
    }

    println(" The counter is : $counter  ")

    return result
}
