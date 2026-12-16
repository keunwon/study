import java.util.StringTokenizer

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    while (true) {
        val input = br.readLine() ?: break
        val st = StringTokenizer(input)
        val a = st.nextToken().toInt()
        val b = st.nextToken().toInt()

        bw.write("${a + b}\n")
    }

    bw.flush()
    bw.close()
}