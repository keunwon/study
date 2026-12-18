import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val st = StringTokenizer(br.readLine())
    val n = st.nextToken().toInt()
    val m = st.nextToken().toInt()
    val r = st.nextToken().toInt()
    val graph = Array(n + 1) { mutableListOf<Int>() }

    repeat(m) {
        val st = StringTokenizer(br.readLine())
        val u = st.nextToken().toInt()
        val v = st.nextToken().toInt()

        graph[u].add(v)
        graph[v].add(u)
    }

    for (list in graph) {
        list.sort()
    }

    val q = ArrayDeque<Int>(n).apply { addLast(r) }
    val orders = IntArray(n + 1)
    var order = 0

    orders[r] = ++order

    while (q.isNotEmpty()) {
        val cur = q.removeFirst()

        for (adj in graph[cur]) {
            if (orders[adj] == 0) {
                orders[adj] = ++order
                q.addLast(adj)
            }
        }
    }

    for (i in 1..n) {
        bw.write("${orders[i]}\n")
    }

    bw.flush()
    bw.close()
    br.close()
}