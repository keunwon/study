import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val q = PriorityQueue<Int>(compareByDescending { it })

    repeat(n) {
        val x = br.readLine().toInt()

        if (x == 0) {
            bw.write(
                if (q.isNotEmpty()) q.poll().toString()
                else "0"
            )
            bw.newLine()
        } else {
            q.offer(x)
        }
    }

    bw.flush()
    bw.close()
    br.close()
}