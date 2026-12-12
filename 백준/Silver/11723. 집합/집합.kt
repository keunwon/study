import java.util.StringTokenizer

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val visited = BooleanArray(21)

    repeat(n) {
        val st = StringTokenizer(br.readLine())

        when (st.nextToken()) {
            "add" -> {
                val x = st.nextToken().toInt()
                visited[x] = true
            }

            "remove" -> {
                val x = st.nextToken().toInt()
                visited[x] = false
            }

            "check" -> {
                val x = st.nextToken().toInt()
                bw.write(if (visited[x]) "1" else "0")
                bw.newLine()
            }

            "toggle" -> {
                val x = st.nextToken().toInt()
                visited[x] = !visited[x]
            }

            "all" -> {
                visited.fill(true)
            }

            "empty" -> {
                visited.fill(false)
            }
        }
    }

    bw.flush()
    br.close()
    bw.close()
}