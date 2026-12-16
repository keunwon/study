import java.util.StringTokenizer

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    while (true) {
        val st = StringTokenizer(br.readLine())
        val (a, b, c) = IntArray(3) { st.nextToken().toInt() }.apply { sort() }

        if (a == 0 && b == 0 && c == 0) {
            break
        }

        bw.write(
            if (c * c == a * a + b * b) {
                "right\n"
            } else {
                "wrong\n"
            }
        )
    }

    bw.flush()
    bw.close()
    br.close()
}