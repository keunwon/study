import java.util.StringTokenizer

fun main() {
    val bw = System.out.bufferedWriter()
    val (n, x) = readln().split(" ").map { it.toInt() }
    val st = StringTokenizer(readln())

    repeat(n) {
        val m = st.nextToken().toInt()
        if (m < x) {
            bw.write("$m ")
        }
    }

    bw.flush()
    bw.close()
}