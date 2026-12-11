fun main() {
    val input = readln()
    val word = input.lowercase()
    val alphabet = IntArray(26)

    for (c in word) {
        ++alphabet[c - 'a']
    }

    var maxCount = 0
    var target = '?'

    for (i in 0 until 26) {
        if (alphabet[i] > maxCount) {
            maxCount = alphabet[i]
            target = 'A' + i
        } else if (alphabet[i] == maxCount) {
            target = '?'
        }
    }

    println(target)
}