import java.util.StringTokenizer
import java.util.PriorityQueue

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val st = StringTokenizer(br.readLine())
    val n = st.nextToken().toInt()
    val k = st.nextToken().toInt()
    val dp = IntArray(100_001) { 1e9.toInt() }.apply { this[n] = 0 }
    val q = PriorityQueue<Pair<Int, Int>>(compareBy { it.second }).apply { offer(n to 0) }

    while (q.isNotEmpty()) {
        val (pos, d) = q.poll()

        if (pos == k || d > dp[pos]) {
            continue
        }

        val pre = pos - 1
        val next = pos + 1
        val jump = pos * 2

        if (pre in dp.indices && dp[pre] > d + 1) {
            dp[pre] = d + 1
            q.offer(pre to d + 1)
        }

        if (next in dp.indices && dp[next] > d + 1) {
            dp[next] = d + 1
            q.offer(next to d + 1)
        }

        if (jump in dp.indices && dp[jump] > d) {
            dp[jump] = d
            q.offer(jump to d)
        }
    }

    bw.write(dp[k].toString())

    bw.flush()
    br.close()
    bw.close()
}
