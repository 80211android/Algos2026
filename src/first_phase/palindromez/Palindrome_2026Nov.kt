package first_phase.palindromez

fun main(args: Array<String>) {

    println(" Palindrome one")

    val word = "abcxctba"
    checkPalindrome(word)
}

fun checkPalindrome(word: String): Boolean {

    var end = word.length -1
    var init = 0


//    for (i in 0 .. end) {end


    while (init < end) {

        println(" $init    ${word[init]}   and    $end     ${word[end]}")

        if (word[init] != word[end]) {
            println(" $word is not a palindrome")
            return false
        }
        init++
        end--

    }
    println(" $word is a palindrome")
    return true
}