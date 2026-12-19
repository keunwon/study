import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val grid = Array(n) { BooleanArray(n) }

    for (i in 0 until n) {
        val st = StringTokenizer(br.readLine())
        for (j in 0 until n) {
            val x = st.nextToken()
            if (x == "1") {
                grid[i][j] = true
            }
        }
    }

    var one = 0
    var zero = 0

    fun dfs(r: Int, c: Int, size: Int) {
        val target = grid[r][c]
        var valid = true

        for (i in r until r + size) {
            for (j in c until c + size) {
                if (grid[i][j] != target) {
                    valid = false
                    break
                }
            }
        }

        if (valid) {
            if (target) ++one else ++zero
            return
        }

        val m = size / 2
        dfs(r, c, m)
        dfs(r, c + m, m)
        dfs(r + m, c, m)
        dfs(r + m, c + m, m)
    }

    dfs(0, 0, grid.size)

    bw.write("$zero\n$one\n")
    bw.flush()

    bw.close()
    br.close()
}
