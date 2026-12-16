import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val t = br.readLine().toInt()
    repeat(t) {
        val st = StringTokenizer(br.readLine())
        val r = st.nextToken().toInt()
        val str = st.nextToken()
        val sb = StringBuilder(r * str.length)

        for (c in str) {
            repeat(r) { sb.append(c) }
        }

        bw.write(sb.toString())
        bw.newLine()
    }

    bw.flush()
    bw.close()
    br.close()
}