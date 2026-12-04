package first_phase.anagrams

fun main(args: Array<String>) {

    val words = listOf("abc", "def", "ghi", "jkl", "mno", "wxyz", "bca", "nom", "hig", "fed", "cab", "jlk")
    sortAnagrams(words)
}

fun sortAnagrams(list: List<String>){

    val map: HashMap<String, List<String>> = HashMap()

    for (word in list) {
        val sortedWord = word.toCharArray().sorted().joinToString("")
        if (map.containsKey(sortedWord)) {
            val listOfWords = map[sortedWord]
            val newList = listOfWords?.toMutableList() ?: mutableListOf()
            newList.add(word)
            map[sortedWord] = newList
        } else {
            map[sortedWord] = listOf(word)
        }
    }

    printMapex(map)
}

fun printMapex(map: HashMap<String, List<String>>){

    for (key in map.keys){
        print(" $key:    ")

        val list: List<String> = map[key] ?: emptyList()
        for (word in list) {
            print("$word, ")
        }
        print(" \n")
    }
}