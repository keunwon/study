import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    var st = StringTokenizer(br.readLine())
    val n = st.nextToken().toInt()
    val m = st.nextToken().toInt()
    val graph = Array(n + 1) { mutableListOf<Pair<Int, Int>>() }
    val q = PriorityQueue<Pair<Int, Int>>(compareBy { it.first }).apply { offer(1 to 0) }
    val dist = IntArray(n + 1) { 1e9.toInt() }.apply {
        set(0, 0)
        set(1, 0)
    }

    repeat(m) {
        st = StringTokenizer(br.readLine())
        val (u, v, d) = IntArray(3) { st.nextToken().toInt() }

        graph[u].add(v to d)
        graph[v].add(u to d)
    }

    while (q.isNotEmpty()) {
        val (curId, curD) = q.poll()

        if (curId == n || curD > dist[curId]) {
            continue
        }

        for ((id, d) in graph[curId]) {
            val nextD = curD + d
            if (dist[id] > nextD) {
                dist[id] = nextD
                q.offer(id to nextD)
            }
        }
    }

    println(dist[n])
}
