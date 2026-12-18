import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val (n, m, k, x) = br.readLine().split(" ").map { it.toInt() }
    val graph = Array(n + 1) { mutableListOf<Int>() }
    val q = ArrayDeque<Pair<Int, Int>>().apply { addLast(x to 0) }
    val dist = IntArray(n + 1) { 1e9.toInt() }.apply { set(x, 0) }

    repeat(m) {
        val st = StringTokenizer(br.readLine())
        val u = st.nextToken().toInt()
        val v = st.nextToken().toInt()
        graph[u].add(v)
    }

    while (q.isNotEmpty()) {
        val (id, d) = q.removeFirst()

        if (d > dist[id]) {
            continue
        }

        for (adj in graph[id]) {
            val nextD = d + 1
            if (dist[adj] > nextD) {
                dist[adj] = nextD
                q.addLast(adj to nextD)
            }
        }
    }

    var isWrite = false
    for (i in 1..n) {
        if (dist[i] == k) {
            isWrite = true
            bw.write("$i\n")
        }
    }

    if (!isWrite) {
        bw.write("-1")
    }

    bw.flush()
    bw.close()
    br.close()
}