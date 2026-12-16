import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val words = TreeSet<String>(compareBy({ it.length }, { it }))

    repeat(n) {
        val w = br.readLine()
        words.add(w)
    }

    for (w in words) {
        bw.write(w)
        bw.newLine()
    }

    bw.flush()
    bw.close()
    br.close()
}