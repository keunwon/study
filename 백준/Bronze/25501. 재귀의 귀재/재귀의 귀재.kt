fun main() {
    val br = System.`in`.bufferedReader()
    val t = br.readLine().toInt()

    repeat(t) {
        val str = br.readLine()
        var l = 0
        var r = str.lastIndex
        var count = 0
        var valid = true

        while (l < r) {
            ++count
            if (str[l++] != str[r--]) {
                valid = false
                --count
                break
            }
        }

        val f = if (valid) 1 else 0
        println("$f ${count + 1}")
    }
}