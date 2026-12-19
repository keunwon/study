import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()
    val dr = intArrayOf(-1, 1, 0, 0)
    val dc = intArrayOf(0, 0, -1, 1)

    val t = br.readLine().toInt()
    repeat(t) { _ ->
        val st = StringTokenizer(br.readLine())
        val m = st.nextToken().toInt()
        val n = st.nextToken().toInt()
        val k = st.nextToken().toInt()
        val grid = Array(n) { BooleanArray(m) }

        repeat(k) {
            val st = StringTokenizer(br.readLine())
            val x = st.nextToken().toInt()
            val y = st.nextToken().toInt()
            grid[y][x] = true
        }

        var count = 0
        for (i in 0 until n) {
            for (j in 0 until m) {
                if (!grid[i][j]) {
                    continue
                }

                val q = LinkedList<Pair<Int, Int>>().apply { offer(i to j) }
                grid[i][j] = true
                ++count

                while (q.isNotEmpty()) {
                    val cur = q.poll()

                    for (dir in 0 until 4) {
                        val nr = cur.first + dr[dir]
                        val nc = cur.second + dc[dir]

                        if (nr in grid.indices && nc in grid[0].indices && grid[nr][nc]) {
                            grid[nr][nc] = false
                            q.offer(nr to nc)
                        }
                    }
                }
            }
        }

        bw.write("${count}\n")
    }

    bw.close()
    br.close()
}
