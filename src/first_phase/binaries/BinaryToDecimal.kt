package first_phase.binaries

import first_phase.anagrams.ocurrance_of_anagram.findOcurrancesOfAnagram


fun main(args: Array<String>) {

//    val binary = "1101"
    val binary = "110000101"

    val result = binaryToDecimal(binary)

    println(" $binary to decimal is   $result")
}

fun binaryToDecimal(binary: String): Int {

    var sum = 0
    var power = 1

    for(counter in binary.length -1 downTo 0) {

        sum += power * binary[counter].digitToInt()
        println(binary[counter].digitToInt())
        power *= 2
    }

    return sum
}