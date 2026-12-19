fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val visited = BooleanArray(2_000_001)

    repeat(n) {
        val x = br.readLine().toInt() + 1_000_000
        visited[x] = true
    }

    val sb = StringBuilder()
    for (i in visited.indices) {
        if (visited[i]) {
            val x = i - 1_000_000
            sb.append("$x\n")
        }
    }

    bw.write(sb.toString())
    bw.flush()

    bw.close()
    br.close()
}
