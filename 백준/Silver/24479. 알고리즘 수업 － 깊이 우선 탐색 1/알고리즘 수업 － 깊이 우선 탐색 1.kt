import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val st = StringTokenizer(br.readLine())
    val n = st.nextToken().toInt()
    val m = st.nextToken().toInt()
    val r = st.nextToken().toInt()
    val graph = Array(n + 1) { mutableListOf<Int>() }
    val visited = BooleanArray(n + 1)
    val orders = IntArray(n + 1)
    var order = 0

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

    fun dfs(cur: Int, depth: Int) {
        visited[cur] = true
        orders[cur] = ++order

        for (adj in graph[cur]) {
            if (!visited[adj]) {
                visited[adj] = true
                dfs(adj, depth + 1)
            }
        }
    }

    dfs(r, 0)

    for (i in 1..n) {
        bw.write("${orders[i]}\n")
    }

    bw.flush()
    bw.close()
    br.close()
}