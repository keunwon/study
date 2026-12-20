import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    var st = StringTokenizer(br.readLine())
    val n = st.nextToken().toInt()
    val m = st.nextToken().toInt()
    val q = PriorityQueue<Long>()

    st = StringTokenizer(br.readLine())
    repeat(n) { q.offer(st.nextToken().toLong()) }

    repeat(m) {
        val sum = q.poll() + q.poll()
        repeat(2) { q.offer(sum) }
    }

    val total = q.sum()
    bw.write("$total\n")

    bw.flush()
    bw.close()
    br.close()
}