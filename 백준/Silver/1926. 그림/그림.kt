import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val (n, m) = br.readLine().split(" ").map { it.toInt() }
    val grid = Array(n) {
        val st = StringTokenizer(br.readLine())
        CharArray(m) { st.nextToken()[0] }
    }

    fun dfs(r: Int, c: Int): Int {
        if (r !in grid.indices || c !in grid[0].indices || grid[r][c] == '0') {
            return 0
        }

        grid[r][c] = '0'
        return 1 + dfs(r - 1, c) + dfs(r + 1, c) + dfs(r, c - 1) + dfs(r, c + 1)
    }

    var total = 0
    var maxArea = 0

    for (i in 0 until n) {
        for (j in 0 until m) {
            if (grid[i][j] == '1') {
                val area = dfs(i, j)
                maxArea = maxOf(maxArea, area)
                ++total
            }
        }
    }

    bw.write("${total}\n${maxArea}\n")

    bw.flush()
    bw.close()
    br.close()
}