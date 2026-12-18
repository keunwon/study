import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val m = br.readLine().toInt()
    val graph = Array(n + 1) { mutableListOf<Int>() }
    val visited = BooleanArray(n + 1)

    repeat(m) {
        val st = StringTokenizer(br.readLine())
        val u = st.nextToken().toInt()
        val v = st.nextToken().toInt()

        graph[u].add(v)
        graph[v].add(u)
    }

    fun dfs(cur: Int) {
        if (visited[cur]) {
            return
        }

        visited[cur] = true

        for (adj in graph[cur]) {
            if (!visited[adj]) {
                dfs(adj)
            }
        }
    }

    dfs(1)

    val count = visited.count { it }
    bw.write("${count - 1}\n")

    bw.flush()
    bw.close()
    br.close()
}