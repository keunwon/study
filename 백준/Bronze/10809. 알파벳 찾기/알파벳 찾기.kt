fun main() {
    val s = readln()
    val alphabet = IntArray(26) { -1 }

    for (i in s.indices) {
        val c = s[i] - 'a'
        if (alphabet[c] == -1) {
            alphabet[c] = i
        }
    }

    println(alphabet.joinToString(" "))
}