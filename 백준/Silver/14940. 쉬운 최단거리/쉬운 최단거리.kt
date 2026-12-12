import java.util.StringTokenizer

fun solution(grid: Array<IntArray>): Array<IntArray> {
    val result = Array(grid.size) { IntArray(grid[0].size) { -1 } }
    val q = ArrayDeque<Triple<Int, Int, Int>>()
    val dr = intArrayOf(-1, 1, 0, 0)
    val dc = intArrayOf(0, 0, -1, 1)

    for (i in grid.indices) {
        for (j in grid[i].indices) {
            if (grid[i][j] == 2) {
                result[i][j] = 0
                q.addLast(Triple(i, j, 0))
            } else if (grid[i][j] == 0) {
                result[i][j] = 0
            }
        }
    }

    while (q.isNotEmpty()) {
        val (r, c, d) = q.removeFirst()

        for (dir in 0 until 4) {
            val nr = r + dr[dir]
            val nc = c + dc[dir]

            if (nr in grid.indices && nc in grid[0].indices && grid[nr][nc] == 1 && result[nr][nc] == -1) {
                result[nr][nc] = d + 1
                q.addLast(Triple(nr, nc, d + 1))
            }
        }
    }

    return result
}

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    var st = StringTokenizer(br.readLine())
    val (n, m) = IntArray(2) { st.nextToken().toInt() }
    val grid = Array(n) {
        st = StringTokenizer(br.readLine())
        IntArray(m) { st.nextToken().toInt() }
    }

    val res = solution(grid)
    res.forEach { arr ->
        bw.write(arr.joinToString(" "))
        bw.newLine()
    }

    bw.flush()
    br.close()
    bw.close()
}