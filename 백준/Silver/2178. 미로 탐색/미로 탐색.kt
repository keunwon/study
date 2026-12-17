import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val st = StringTokenizer(br.readLine())
    val (n, m) = IntArray(2) { st.nextToken().toInt() }
    val grid = Array(n) { br.readLine().toCharArray() }
    val q = LinkedList<Triple<Int, Int, Int>>().apply { offer(Triple(0, 0, 1)) }
    val visited = Array(n) { BooleanArray(m) }.apply { this[0][0] = true }

    val dr = intArrayOf(-1, 1, 0, 0)
    val dc = intArrayOf(0, 0, -1, 1)

    while (q.isNotEmpty()) {
        val (r, c, d) = q.poll()

        if (r == n - 1 && c == m - 1) {
            bw.write(d.toString())
            break
        }

        for (dir in 0 until 4) {
            val nr = r + dr[dir]
            val nc = c + dc[dir]

            if (nr in grid.indices && nc in grid[0].indices && !visited[nr][nc] && grid[nr][nc] == '1') {
                visited[nr][nc] = true
                q.offer(Triple(nr, nc, d + 1))
            }
        }
    }


    bw.flush()
    bw.close()
    br.close()
}