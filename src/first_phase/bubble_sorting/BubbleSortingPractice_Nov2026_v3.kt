package first_phase.bubble_sorting

fun main() {

    val myList = listOf<Int>(83, 17, 42, 95, 6, 61, 28, 74, 39, 52, 11, 88, 33, 67, 24, 79, 45, 13, 56, 91, 38, 72, 5, 49, 84, 21, 63, 97, 30, 58, 14, 76, 47, 22, 69, 35, 81, 9, 54, 93, 26, 48, 71, 16, 60, 37, 85, 43, 8, 66)

    printList(myList)
    val result = sortList(myList)
    printList(result)


    println(" just ix")
}

fun printList(list: List<Int>) {

    for (i in 0 until list.size) {
        print(list[i].toString() + ", ")
    }
}

fun sortList(input: List<Int>): List<Int> {

    val list = input.toMutableList()

    var counter = 0
    var start = 0
    val end = list.size - 1

    while (start < end) {
        if (list[start] > list[start + 1]) {
            val holder = list[start + 1]
            list[start + 1] = list[start]
            list[start] = holder
            start = 0
        } else {
            start++
        }
        counter++
    }

    println(" the counter is  $counter  \n")

    return list
}