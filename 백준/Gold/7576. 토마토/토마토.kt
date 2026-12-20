import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val dr = intArrayOf(-1, 1, 0, 0)
    val dc = intArrayOf(0, 0, -1, 1)

    var st = StringTokenizer(br.readLine())
    val m = st.nextToken().toInt()
    val n = st.nextToken().toInt()
    val grid = Array(n) { CharArray(m) }
    val q = LinkedList<Pair<Int, Int>>()
    var zeroCount = 0

    for (i in 0 until n) {
        st = StringTokenizer(br.readLine())
        for (j in 0 until m) {
            val c = st.nextToken()[0]
            grid[i][j] = c
            if (c == '1') {
                q.offer(i to j)
            } else if (c == '0') {
                ++zeroCount
            }
        }
    }

    var time = 0
    while (q.isNotEmpty()) {
        val size = q.size
        repeat(size) { _ ->
            val cur = q.poll()

            for (dir in 0 until 4) {
                val nr = cur.first + dr[dir]
                val nc = cur.second + dc[dir]

                if (nr in grid.indices && nc in grid[0].indices && grid[nr][nc] == '0') {
                    grid[nr][nc] = '1'
                    q.offer(nr to nc)
                    --zeroCount
                }
            }
        }

        if (q.isNotEmpty()) {
            ++time
        }
    }

    bw.write(if (zeroCount == 0) "$time\n" else "-1\n")

    bw.flush()
    bw.close()
    br.close()
}