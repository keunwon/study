import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    var st = StringTokenizer(br.readLine())
    val (n, m) = IntArray(2) { st.nextToken().toInt() }
    val graph = Array(n + 1) { mutableListOf<Int>() }
    val visited = BooleanArray(n + 1)

    repeat(m) {
        st = StringTokenizer(br.readLine())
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

    var res = 0
    for (i in 1..n) {
        if (!visited[i]) {
            dfs(i)
            ++res
        }
    }

    bw.write(res.toString())

    bw.flush()
    bw.close()
    br.close()
}