fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val grid = Array(n) { BooleanArray(n) }

    for (i in 0 until n) {
        val str = br.readLine()
        for (j in 0 until n) {
            val c = str[j]
            if (c == '1') {
                grid[i][j] = true
            }
        }
    }

    fun dfs(r: Int, c: Int): Int {
        if (r !in grid.indices || c !in grid[0].indices || !grid[r][c]) {
            return 0
        }

        grid[r][c] = false
        return 1 + dfs(r - 1, c) + dfs(r + 1, c) + dfs(r, c - 1) + dfs(r, c + 1)
    }

    val res = mutableListOf<Int>()
    for (i in 0 until n) {
        for (j in 0 until n) {
            if (grid[i][j]) {
                val area = dfs(i, j)
                res.add(area)
            }
        }
    }

    res.sort()

    bw.write("${res.size}\n${res.joinToString(System.lineSeparator())}")
    bw.flush()

    bw.close()
    br.close()
}
