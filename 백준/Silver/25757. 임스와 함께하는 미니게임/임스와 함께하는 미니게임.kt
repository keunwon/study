import java.util.StringTokenizer

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val st = StringTokenizer(br.readLine())
    val n = st.nextToken().toInt()
    val type = st.nextToken()
    val m = when (type) {
        "Y" -> 1
        "F" -> 2
        "O" -> 3
        else -> 0
    }
    val ids = HashSet<String>(n * 2)

    repeat(n) {
        val id = br.readLine()
        ids.add(id)
    }

    bw.write((ids.size / m).toString())

    bw.flush()
    br.close()
    bw.close()
}
