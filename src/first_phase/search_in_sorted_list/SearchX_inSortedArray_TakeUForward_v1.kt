package first_phase.search_in_sorted_list

import first_phase.two_sum.takeuforward.findTwoSum


fun main(args: Array<String>) {

    val list = listOf(-1,0,3,5,9,12)
    val target = 6

    val result = findTheIndex(list, target)
    println(" Target  ${if (result) "found" else " Not found"} ")
}

fun findTheIndex(list: List<Int>, target: Int): Boolean {

    if (list.isEmpty())  return false
    val middle = list.size / 2
    val middleNum = list[middle]
    if (list[middle] == target) {
        println(" Target  $target found at  ${list[middle]}")
        return true
    }

    if (list.size == 1) return false

    if (list[middle] > target) {
        val newList = list.subList(0, middle + 1)
        val result = findTheIndex(newList, target)
        if (result) return true else return false
    } else if (list[middle] < target) {
        val newList = list.subList(middle + 1, list.lastIndex)
        val result = findTheIndex(newList, target)
        return if (result) true else false
    }

    return false
}
