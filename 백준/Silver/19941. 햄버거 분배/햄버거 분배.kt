import java.util.StringTokenizer

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val st = StringTokenizer(br.readLine())
    val (n, k) = IntArray(2) { st.nextToken().toInt() }
    val str = br.readLine()
    val visited = BooleanArray(n)
    var res = 0

    for (i in str.indices) {
        if (str[i] == 'P') {
            val s = maxOf(0, i - k)
            val e = minOf(i + k, n - 1)

            for (j in s..e) {
                if (!visited[j] && str[j] == 'H') {
                    visited[j] = true
                    ++res
                    break
                }
            }
        }
    }

    bw.write(res.toString())

    bw.flush()
    br.close()
    bw.close()
}