import java.util.PriorityQueue

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val q = PriorityQueue<Int>()
    val x = br.readLine().toInt()
    repeat(x) {
        val n = br.readLine().toInt()
        if (n == 0) {
            bw.write(
                if (q.isEmpty()) "0" else q.poll().toString()
            )
            bw.newLine()
        } else {
            q.offer(n)
        }
    }

    bw.flush()
    br.close()
    bw.close()
}