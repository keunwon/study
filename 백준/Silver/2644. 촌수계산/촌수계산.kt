import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()

    val n = br.readLine().toInt()
    val (a, b) = br.readLine().split(" ").map { it.toInt() }
    val m = br.readLine().toInt()
    val graph = Array(n + 1) { mutableListOf<Int>() }

    repeat(m) {
        val st = StringTokenizer(br.readLine())
        val x = st.nextToken().toInt()
        val y = st.nextToken().toInt()

        graph[x].add(y)
        graph[y].add(x)
    }

    val q = ArrayDeque<Pair<Int, Int>>(n).apply { addLast(a to 0) }
    val visited = BooleanArray(n + 1)

    while (q.isNotEmpty()) {
        val (id, x) = q.removeFirst()

        if (id == b) {
            println(x)
            return
        }

        for (adj in graph[id]) {
            if (!visited[adj]) {
                visited[adj] = true
                q.addLast(Pair(adj, x + 1))
            }
        }
    }

    println(-1)
    br.close()
}