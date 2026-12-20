fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val grid = Array(n) { br.readLine() }
    val visited = Array(n) { BooleanArray(n) }

    fun dfs(r: Int, c: Int, target: Char, cvd: Boolean) {
        if (r !in grid.indices || c !in grid[0].indices || visited[r][c]) {
            return
        }

        val color = grid[r][c]

        if (
            color == target ||
            (cvd && target != 'B' && (color == 'R' || color == 'G'))
        ) {
            visited[r][c] = true
            dfs(r - 1, c, target, cvd)
            dfs(r + 1, c, target, cvd)
            dfs(r, c - 1, target, cvd)
            dfs(r, c + 1, target, cvd)
        }
    }

    var area = 0
    for (i in grid.indices) {
        for (j in grid[i].indices) {
            if (!visited[i][j]) {
                dfs(i, j, grid[i][j], false)
                ++area
            }
        }
    }
    bw.write("$area ")

    area = 0
    repeat(n) { i -> visited[i].fill(false) }

    for (i in grid.indices) {
        for (j in grid[i].indices) {
            if (!visited[i][j]) {
                dfs(i, j, grid[i][j], true)
                ++area
            }
        }
    }
    bw.write("$area\n")



    bw.flush()
    bw.close()
    br.close()
}