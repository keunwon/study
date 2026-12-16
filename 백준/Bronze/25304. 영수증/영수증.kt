import java.util.StringTokenizer

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    var x = br.readLine().toInt()
    val n = br.readLine().toInt()

    repeat(n) {
        val st = StringTokenizer(br.readLine())
        val a = st.nextToken().toInt()
        val b = st.nextToken().toInt()

        x -= a * b
    }

    bw.write(if (x == 0) "Yes" else "No")

    bw.flush()
    bw.close()
    br.close()
}