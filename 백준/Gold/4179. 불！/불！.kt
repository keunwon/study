import java.util.StringTokenizer

fun solution(grid: Array<CharArray>): String {
    val q = ArrayDeque<Node>(100)
    val visited = Array(grid.size) { BooleanArray(grid[0].size) }

    for (i in grid.indices) {
        for (j in grid[i].indices) {
            when (grid[i][j]) {
                'J' -> {
                    grid[i][j] = '.'
                    visited[i][j] = true
                    q.addLast(Node(i, j, 1, 'J'))
                }

                'F' -> q.addFirst(Node(i, j, 1, 'F'))
            }
        }
    }

    val dr = intArrayOf(-1, 1, 0, 0)
    val dc = intArrayOf(0, 0, -1, 1)

    while (q.isNotEmpty()) {
        val cur = q.removeFirst()

        for (dir in 0 until 4) {
            val nr = cur.r + dr[dir]
            val nc = cur.c + dc[dir]

            if (nr !in grid.indices || nc !in grid[0].indices) {
                if (cur.type == 'J') {
                    return "${cur.time}"
                }
                continue
            }

            if (grid[nr][nc] != '.') {
                continue
            }

            if (cur.type == 'J' && !visited[nr][nc]) {
                visited[nr][nc] = true
                q.addLast(Node(nr, nc, cur.time + 1, cur.type))
            } else if (cur.type == 'F') {
                grid[nr][nc] = 'F'
                q.addLast(Node(nr, nc, cur.time + 1, cur.type))
            }
        }
    }

    return "IMPOSSIBLE"
}

private class Node(val r: Int, val c: Int, val time: Int, val type: Char)

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val st = StringTokenizer(br.readLine())
    val (r, _) = IntArray(2) { st.nextToken().toInt() }
    val grid = Array(r) { br.readLine().toCharArray() }

    bw.write(solution(grid))

    bw.flush()
    br.close()
    bw.close()
}