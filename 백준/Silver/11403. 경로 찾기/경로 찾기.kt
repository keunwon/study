import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val grid = Array(n) { CharArray(n) }

    for (i in 0 until n) {
        val st = StringTokenizer(br.readLine())
        for (j in 0 until n) {
            grid[i][j] = st.nextToken()[0]
        }
    }

    for (i in 0 until n) {
        for (j in 0 until n) {
            for (k in 0 until n) {
                if (grid[j][i] == '1' && grid[i][k] == '1') {
                    grid[j][k] = '1'
                }
            }
        }
    }

    for (i in 0 until n) {
        val str = grid[i].joinToString(" ")
        bw.write("$str\n")
    }

    bw.flush()
    bw.close()
    br.close()
}
