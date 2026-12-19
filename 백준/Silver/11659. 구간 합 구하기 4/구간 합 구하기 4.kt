import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    var st = StringTokenizer(br.readLine())
    val n = st.nextToken().toInt()
    val m = st.nextToken().toInt()

    st = StringTokenizer(br.readLine())
    val prefixSum = IntArray(n + 1)
    for (i in 1..n) {
        val x = st.nextToken().toInt()
        prefixSum[i] = prefixSum[i - 1] + x
    }

    val sb = StringBuilder()
    repeat(m) {
        st = StringTokenizer(br.readLine())
        val s = st.nextToken().toInt()
        val e = st.nextToken().toInt()
        val sum = prefixSum[e] - prefixSum[s - 1]

        sb.append("$sum\n")
    }

    bw.write(sb.toString())
    bw.flush()

    bw.close()
    br.close()
}
