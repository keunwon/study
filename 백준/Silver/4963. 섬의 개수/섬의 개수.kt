import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val dr = intArrayOf(-1, -1, -1, 0, 0, 1, 1, 1)
    val dc = intArrayOf(-1, 0, 1, -1, 1, -1, 0, 1)

    fun dfs(grid: Array<CharArray>, r: Int, c: Int) {
        if (r !in grid.indices || c !in grid[0].indices || grid[r][c] == '0') {
            return
        }

        grid[r][c] = '0'

        for (dir in 0 until 8) {
            val nr = r + dr[dir]
            val nc = c + dc[dir]
            dfs(grid, nr, nc)
        }
    }

    while (true) {
        val st = StringTokenizer(br.readLine())
        val w = st.nextToken().toInt()
        val h = st.nextToken().toInt()

        if (w == 0 && h == 0) {
            break
        }

        val grid = Array(h) {
            val st = StringTokenizer(br.readLine())
            CharArray(w) { st.nextToken()[0] }
        }

        var area = 0
        for (i in 0 until h) {
            for (j in 0 until w) {
                if (grid[i][j] == '1') {
                    dfs(grid, i, j)
                    ++area
                }
            }
        }

        bw.write("$area\n")
    }


    bw.flush()
    bw.close()
    br.close()
}