import java.util.StringTokenizer

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val st = StringTokenizer(br.readLine())
    val (n, m) = IntArray(2) { st.nextToken().toInt() }
    val dist = IntArray(100_001) { 1e9.toInt() }
    val q = ArrayDeque<Int>()

    dist[n] = 0
    q.addLast(n)

    while (q.isNotEmpty()) {
        val cur = q.removeFirst()

        for (x in intArrayOf(cur - 1, cur + 1, cur * 2)) {
            if (x in dist.indices && dist[x] > dist[cur] + 1) {
                dist[x] = dist[cur] + 1
                q.addLast(x)
            }
        }
    }

    bw.write(dist[m].toString())

    bw.flush()
    br.close()
    bw.close()
}